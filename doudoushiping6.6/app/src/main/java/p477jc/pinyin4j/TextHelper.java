package p477jc.pinyin4j;

/* renamed from: jc.pinyin4j.TextHelper */
/* loaded from: classes.dex */
class TextHelper {
    TextHelper() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String extractToneNumber(String str) {
        return str.substring(str.length() - 1);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String extractPinyinString(String str) {
        return str.substring(0, str.length() - 1);
    }
}
