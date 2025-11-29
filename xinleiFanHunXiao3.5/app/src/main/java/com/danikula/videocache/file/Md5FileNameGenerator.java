package com.danikula.videocache.file;

/* loaded from: classes7.dex */
public class Md5FileNameGenerator implements FileNameGenerator {
    private static final int MAX_EXTENSION_LENGTH = 4;

    @Override // com.danikula.videocache.file.FileNameGenerator
    public String getCacheRoot() {
        return "";
    }

    @Override // com.danikula.videocache.file.FileNameGenerator
    public String generate(String str) {
        String generateFolder = generateFolder(str);
        String generateFileName = generateFileName(str);
        return generateFolder + "/" + generateFileName;
    }

    @Override // com.danikula.videocache.file.FileNameGenerator
    public String generate(String str, String str2) {
        String generateFolder = generateFolder(str);
        String generateFileName = generateFileName(str2);
        return generateFolder + "/" + generateFileName;
    }

    private String getExtension(String str) {
        int lastIndexOf = str.lastIndexOf(46);
        return (lastIndexOf == -1 || lastIndexOf <= str.lastIndexOf(47) || (lastIndexOf + 2) + 4 <= str.length()) ? "" : str.substring(lastIndexOf + 1, str.length());
    }

    public String getFileName(String str) {
        int lastIndexOf = str.lastIndexOf(46);
        int lastIndexOf2 = str.lastIndexOf(47);
        return (lastIndexOf == -1 || lastIndexOf <= lastIndexOf2 || (lastIndexOf + 2) + 4 <= str.length()) ? "" : str.substring(lastIndexOf2 + 1, lastIndexOf);
    }

    public String generateFileName(String str) {
        int lastIndexOf = str.lastIndexOf(46);
        int lastIndexOf2 = str.lastIndexOf(47);
        return (lastIndexOf == -1 || lastIndexOf <= lastIndexOf2 || (lastIndexOf + 2) + 4 <= str.length()) ? "" : str.substring(lastIndexOf2 + 1, str.length());
    }

    public String generateFolder(String str) {
        return FileNameUtil.generateFolder(str);
    }
}
