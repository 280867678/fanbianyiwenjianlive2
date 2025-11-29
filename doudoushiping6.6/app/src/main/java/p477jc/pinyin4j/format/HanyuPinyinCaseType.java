package p477jc.pinyin4j.format;

/* renamed from: jc.pinyin4j.format.HanyuPinyinCaseType */
/* loaded from: classes.dex */
public class HanyuPinyinCaseType {
    protected String name;
    public static final HanyuPinyinCaseType UPPERCASE = new HanyuPinyinCaseType("UPPERCASE");
    public static final HanyuPinyinCaseType LOWERCASE = new HanyuPinyinCaseType("LOWERCASE");

    public String getName() {
        return this.name;
    }

    protected void setName(String str) {
        this.name = str;
    }

    protected HanyuPinyinCaseType(String str) {
        setName(str);
    }
}
