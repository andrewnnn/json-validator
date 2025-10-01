package org.example;

import java.io.*;
import java.util.Arrays;

public class JsonParser {

    public static int main(String[] args) throws IOException {
        int VALID_CODE = 0;
        int INVALID_CODE = 1;

        if (args.length != 1) {
            System.out.println("Usage: ./jsonparser.sh <file>");
            return INVALID_CODE;
        }

        String jsonFile = args[0];
        BufferedReader reader = new BufferedReader(new FileReader(jsonFile));

        boolean openBrace = false;
        boolean openBracePresent = false;
        boolean array = false;
        boolean arrayPresent = false;
        boolean quotes = false;
        boolean key = false;

        int characterCode;
        while ((characterCode = reader.read()) != -1) {
            char c = (char) characterCode;

            if (c == '{') {
                openBrace = !openBrace;
                key = !key;
                openBracePresent = true;
            } else if (c == '}') {
                openBrace = !openBrace;
            } else if (c == '[' || c == ']') {
                array = !array;
                arrayPresent = true;
            } else if (key && c == '"') {
                while ((characterCode = reader.read()) != -1) {
                    c = (char) characterCode;
                    if (c == '"') {
                        key = !key;
                        break;
                    }
                }
            } else if (c == '"') {
                quotes = !quotes;
            } else if (quotes == false && c == 't') {
                char[] cbuf = new char[3];
                char[] rue = {'r', 'u', 'e'};
                if (reader.read(cbuf) == -1 && cbuf != rue) {
                    return INVALID_CODE;
                };
            } else if (quotes == false && c == 'f') {
                char[] cbuf = new char[4];
                char[] alse = {'a', 'l', 's', 'e'};
                if (reader.read(cbuf) == -1 && cbuf != alse) {
                    return INVALID_CODE;
                };
            } else if (quotes == false && c == 'n') {
                char[] cbuf = new char[3];
                char[] ull = {'u', 'l', 'l'};
                if (reader.read(cbuf) == -1 && cbuf != ull) {
                    return INVALID_CODE;
                };
            } else if (quotes == false && isDigit(c) ) {
                while ((characterCode = reader.read()) != -1) {
                    c = (char) characterCode;
                    if (c == '\n' || c == ',') {
                        break;
                    } else {
                        if (!isDigit(c))
                            return INVALID_CODE;
                    }
                }
            } else if (c == '[' || c == ']') {
                array = !array;
            } else if (c == ':' && key) {
                break;
            }
        }

        if ( (openBracePresent || arrayPresent) &&
                openBrace == false && quotes == false && array == false && key == false ) {
            return VALID_CODE;
        }

        System.out.println(jsonFile + " is not valid");
        return INVALID_CODE;

    }

    private static boolean isDigit(char c) {
        return ((int) c >= 48 && (int) c < 58);
    }

    private static boolean isQuoted(String value) {
        value = value.trim();
        return value.endsWith("\"") && value.endsWith("\"");
    }

    private static boolean isString(String value) {
        return isQuoted(value);
    }

    private static boolean isNumeric(String s) {
        for (int i=0; i<s.length(); i++) {
            char c = s.charAt(i);
            if (!Character.isDigit(c))
                return false;
        }
        return true;
    }

    private static boolean isBooleanOrNull(String s) {
        return s.equals("true") || s.equals("false") || s.equals("null");
    }
}