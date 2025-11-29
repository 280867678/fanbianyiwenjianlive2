package p477jc.pinyin4j;

import p477jc.sparta.Element;
import p477jc.sparta.ParseException;

/* renamed from: jc.pinyin4j.PinyinRomanizationTranslator */
/* loaded from: classes.dex */
class PinyinRomanizationTranslator {
    PinyinRomanizationTranslator() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String convertRomanizationSystem(String str, PinyinRomanizationType pinyinRomanizationType, PinyinRomanizationType pinyinRomanizationType2) {
        String extractPinyinString = TextHelper.extractPinyinString(str);
        String extractToneNumber = TextHelper.extractToneNumber(str);
        try {
            Element xpathSelectElement = PinyinRomanizationResource.getInstance().getPinyinMappingDoc().xpathSelectElement("//" + pinyinRomanizationType.getTagName() + "[text()='" + extractPinyinString + "']");
            if (xpathSelectElement == null) {
                return null;
            }
            String xpathSelectString = xpathSelectElement.xpathSelectString("../" + pinyinRomanizationType2.getTagName() + "/text()");
            return xpathSelectString + extractToneNumber;
        } catch (ParseException e) {
            e.printStackTrace();
            return null;
        }
    }
}
