package com.airbnb.lottie.network;

import com.airbnb.lottie.L;

public enum FileExtension {
    Json(".json"),
    Zip(".zip");
    
    public final String extension;

    private FileExtension(String str) {
        this.extension = str;
    }

    public String tempExtension() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(".temp");
        stringBuilder.append(this.extension);
        return stringBuilder.toString();
    }

    public String toString() {
        return this.extension;
    }

    public static FileExtension forFile(String str) {
        for (FileExtension fileExtension : values()) {
            if (str.endsWith(fileExtension.extension)) {
                return fileExtension;
            }
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Unable to find correct extension for ");
        stringBuilder.append(str);
        L.warn(stringBuilder.toString());
        return Json;
    }
}
