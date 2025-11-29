package com.googlecode.mp4parser.p235b.p237b;

import com.googlecode.mp4parser.AbstractC7231a;
import com.googlecode.mp4parser.p228a.AbstractC7232a;
import com.one.cucumber.constants.AbstractC8888a;
import com.one.cucumber.constants.C8915i;
import com.p117c.p118a.C3928g;
import com.p117c.p118a.C3930i;
import com.tomatolive.library.utils.ConstantUtils;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.Locale;

/* renamed from: com.googlecode.mp4parser.b.b.j */
/* loaded from: classes4.dex */
public abstract class AbstractC7354j extends AbstractC7231a {

    /* renamed from: d */
    private static HashMap<String, String> f24470d = new HashMap<>();

    /* renamed from: a */
    int f24471a;

    /* renamed from: b */
    int f24472b;

    /* renamed from: c */
    int f24473c;

    /* renamed from: b */
    protected abstract byte[] mo45572b();

    /* renamed from: c */
    protected abstract int mo45570c();

    /* renamed from: c */
    protected abstract void mo45569c(ByteBuffer byteBuffer);

    /* JADX INFO: Access modifiers changed from: protected */
    public AbstractC7354j(String str, int i) {
        super(str);
        this.f24471a = i;
    }

    /* renamed from: i */
    public String m45585i() {
        HashMap<String, String> hashMap = f24470d;
        String str = hashMap.get("" + this.f24473c);
        if (str != null) {
            return str;
        }
        ByteBuffer wrap = ByteBuffer.wrap(new byte[2]);
        C3930i.m57261b(wrap, this.f24473c);
        wrap.reset();
        return new Locale(C3928g.m57270l(wrap)).getDisplayLanguage();
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: d */
    protected long mo45215d() {
        return mo45570c() + 16;
    }

    /* renamed from: j */
    public int m45584j() {
        return this.f24471a;
    }

    /* renamed from: k */
    public int m45583k() {
        return this.f24472b;
    }

    /* renamed from: a */
    public void m45589a(int i) {
        this.f24472b = i;
    }

    /* renamed from: l */
    public int m45582l() {
        return this.f24473c;
    }

    /* renamed from: b */
    public void m45588b(int i) {
        this.f24473c = i;
    }

    @AbstractC7232a
    /* renamed from: d */
    protected ByteBuffer m45587d(ByteBuffer byteBuffer) {
        int i = byteBuffer.getInt();
        byteBuffer.getInt();
        this.f24471a = byteBuffer.getInt();
        this.f24472b = byteBuffer.getShort();
        int i2 = this.f24472b;
        if (i2 < 0) {
            this.f24472b = i2 + 65536;
        }
        this.f24473c = byteBuffer.getShort();
        int i3 = this.f24473c;
        if (i3 < 0) {
            this.f24473c = i3 + 65536;
        }
        int i4 = i - 16;
        ByteBuffer byteBuffer2 = (ByteBuffer) byteBuffer.duplicate().slice().limit(i4);
        byteBuffer.position(i4 + byteBuffer.position());
        return byteBuffer2;
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: a */
    protected void mo45217a(ByteBuffer byteBuffer) {
        mo45569c(m45587d(byteBuffer));
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: b */
    protected void mo45216b(ByteBuffer byteBuffer) {
        m45586f(byteBuffer);
        byteBuffer.put(mo45572b());
    }

    @AbstractC7232a
    /* renamed from: f */
    protected void m45586f(ByteBuffer byteBuffer) {
        byteBuffer.putInt(mo45570c() + 16);
        byteBuffer.put("data".getBytes());
        byteBuffer.putInt(this.f24471a);
        C3930i.m57261b(byteBuffer, this.f24472b);
        C3930i.m57261b(byteBuffer, this.f24473c);
    }

    static {
        f24470d.put("0", "English");
        f24470d.put("1", "French");
        f24470d.put("2", "German");
        f24470d.put("3", "Italian");
        f24470d.put("4", "Dutch");
        f24470d.put("5", "Swedish");
        f24470d.put(AbstractC8888a.f28876f, "Spanish");
        f24470d.put("7", "Danish");
        f24470d.put(AbstractC8888a.f28878h, "Portuguese");
        f24470d.put(AbstractC8888a.f28879i, "Norwegian");
        f24470d.put("10", "Hebrew");
        f24470d.put(AbstractC8888a.f28881k, "Japanese");
        f24470d.put(AbstractC8888a.f28882l, "Arabic");
        f24470d.put("13", "Finnish");
        f24470d.put("14", "Greek");
        f24470d.put(ConstantUtils.DEFAULT_CHARACTER_LIMIT, "Icelandic");
        f24470d.put("16", "Maltese");
        f24470d.put(C8915i.f29290d, "Turkish");
        f24470d.put("18", "Croatian");
        f24470d.put("19", "Traditional_Chinese");
        f24470d.put(AbstractC8888a.f28883m, "Urdu");
        f24470d.put("21", "Hindi");
        f24470d.put("22", "Thai");
        f24470d.put("23", "Korean");
        f24470d.put("24", "Lithuanian");
        f24470d.put("25", "Polish");
        f24470d.put("26", "Hungarian");
        f24470d.put("27", "Estonian");
        f24470d.put("28", "Lettish");
        f24470d.put("29", "Sami");
        f24470d.put(ConstantUtils.CAR_TIMES_30, "Faroese");
        f24470d.put("31", "Farsi");
        f24470d.put("32", "Russian");
        f24470d.put("33", "Simplified_Chinese");
        f24470d.put("34", "Flemish");
        f24470d.put("35", "Irish");
        f24470d.put("36", "Albanian");
        f24470d.put("37", "Romanian");
        f24470d.put("38", "Czech");
        f24470d.put("39", "Slovak");
        f24470d.put("40", "Slovenian");
        f24470d.put("41", "Yiddish");
        f24470d.put("42", "Serbian");
        f24470d.put("43", "Macedonian");
        f24470d.put("44", "Bulgarian");
        f24470d.put("45", "Ukrainian");
        f24470d.put("46", "Belarusian");
        f24470d.put("47", "Uzbek");
        f24470d.put("48", "Kazakh");
        f24470d.put("49", "Azerbaijani");
        f24470d.put("50", "AzerbaijanAr");
        f24470d.put("51", "Armenian");
        f24470d.put("52", "Georgian");
        f24470d.put("53", "Moldavian");
        f24470d.put("54", "Kirghiz");
        f24470d.put("55", "Tajiki");
        f24470d.put("56", "Turkmen");
        f24470d.put("57", "Mongolian");
        f24470d.put("58", "MongolianCyr");
        f24470d.put("59", "Pashto");
        f24470d.put("60", "Kurdish");
        f24470d.put("61", "Kashmiri");
        f24470d.put("62", "Sindhi");
        f24470d.put("63", "Tibetan");
        f24470d.put("64", "Nepali");
        f24470d.put("65", "Sanskrit");
        f24470d.put("66", "Marathi");
        f24470d.put("67", "Bengali");
        f24470d.put("68", "Assamese");
        f24470d.put("69", "Gujarati");
        f24470d.put("70", "Punjabi");
        f24470d.put("71", "Oriya");
        f24470d.put("72", "Malayalam");
        f24470d.put("73", "Kannada");
        f24470d.put("74", "Tamil");
        f24470d.put("75", "Telugu");
        f24470d.put("76", "Sinhala");
        f24470d.put("77", "Burmese");
        f24470d.put("78", "Khmer");
        f24470d.put("79", "Lao");
        f24470d.put("80", "Vietnamese");
        f24470d.put("81", "Indonesian");
        f24470d.put("82", "Tagalog");
        f24470d.put("83", "MalayRoman");
        f24470d.put("84", "MalayArabic");
        f24470d.put("85", "Amharic");
        f24470d.put("87", "Galla");
        f24470d.put("87", "Oromo");
        f24470d.put("88", "Somali");
        f24470d.put("89", "Swahili");
        f24470d.put("90", "Kinyarwanda");
        f24470d.put("91", "Rundi");
        f24470d.put("92", "Nyanja");
        f24470d.put("93", "Malagasy");
        f24470d.put("94", "Esperanto");
        f24470d.put("128", "Welsh");
        f24470d.put("129", "Basque");
        f24470d.put("130", "Catalan");
        f24470d.put("131", "Latin");
        f24470d.put("132", "Quechua");
        f24470d.put("133", "Guarani");
        f24470d.put("134", "Aymara");
        f24470d.put("135", "Tatar");
        f24470d.put("136", "Uighur");
        f24470d.put("137", "Dzongkha");
        f24470d.put("138", "JavaneseRom");
        f24470d.put("32767", "Unspecified");
    }
}
