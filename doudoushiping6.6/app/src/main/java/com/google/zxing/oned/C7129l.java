package com.google.zxing.oned;

import com.google.zxing.client.result.C7041k;
import com.tencent.smtt.sdk.TbsListener;
import com.tencent.smtt.sdk.TbsMediaPlayer;
import com.tencent.tinker.android.p396dx.instruction.Opcodes;
import java.util.ArrayList;
import java.util.List;
import javax.xml.datatype.DatatypeConstants;

/* renamed from: com.google.zxing.oned.l */
/* loaded from: classes4.dex */
final class C7129l {

    /* renamed from: a */
    private final List<int[]> f23475a = new ArrayList();

    /* renamed from: b */
    private final List<String> f23476b = new ArrayList();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public String m46505a(String str) {
        int[] iArr;
        int i;
        m46506a();
        int parseInt = Integer.parseInt(str.substring(0, 3));
        int size = this.f23475a.size();
        for (int i2 = 0; i2 < size && parseInt >= (i = (iArr = this.f23475a.get(i2))[0]); i2++) {
            if (iArr.length != 1) {
                i = iArr[1];
            }
            if (parseInt <= i) {
                return this.f23476b.get(i2);
            }
        }
        return null;
    }

    /* renamed from: a */
    private void m46504a(int[] iArr, String str) {
        this.f23475a.add(iArr);
        this.f23476b.add(str);
    }

    /* renamed from: a */
    private synchronized void m46506a() {
        if (this.f23475a.isEmpty()) {
            m46504a(new int[]{0, 19}, "US/CA");
            m46504a(new int[]{30, 39}, "US");
            m46504a(new int[]{60, Opcodes.DOUBLE_TO_LONG}, "US/CA");
            m46504a(new int[]{300, 379}, "FR");
            m46504a(new int[]{380}, "BG");
            m46504a(new int[]{383}, "SI");
            m46504a(new int[]{385}, "HR");
            m46504a(new int[]{387}, "BA");
            m46504a(new int[]{400, 440}, "DE");
            m46504a(new int[]{450, 459}, "JP");
            m46504a(new int[]{460, 469}, "RU");
            m46504a(new int[]{471}, "TW");
            m46504a(new int[]{474}, "EE");
            m46504a(new int[]{475}, "LV");
            m46504a(new int[]{476}, "AZ");
            m46504a(new int[]{477}, "LT");
            m46504a(new int[]{478}, "UZ");
            m46504a(new int[]{479}, "LK");
            m46504a(new int[]{480}, "PH");
            m46504a(new int[]{481}, "BY");
            m46504a(new int[]{482}, "UA");
            m46504a(new int[]{484}, "MD");
            m46504a(new int[]{485}, "AM");
            m46504a(new int[]{486}, "GE");
            m46504a(new int[]{487}, "KZ");
            m46504a(new int[]{489}, "HK");
            m46504a(new int[]{490, 499}, "JP");
            m46504a(new int[]{500, TbsListener.ErrorCode.INFO_CODE_FILEREADER_OPENFILEREADER_FILEPATHISNULL}, "GB");
            m46504a(new int[]{520}, "GR");
            m46504a(new int[]{528}, C7041k.f23167b);
            m46504a(new int[]{529}, "CY");
            m46504a(new int[]{531}, "MK");
            m46504a(new int[]{535}, "MT");
            m46504a(new int[]{539}, "IE");
            m46504a(new int[]{540, 549}, "BE/LU");
            m46504a(new int[]{560}, "PT");
            m46504a(new int[]{569}, "IS");
            m46504a(new int[]{570, 579}, "DK");
            m46504a(new int[]{590}, "PL");
            m46504a(new int[]{594}, "RO");
            m46504a(new int[]{599}, "HU");
            m46504a(new int[]{600, 601}, "ZA");
            m46504a(new int[]{603}, "GH");
            m46504a(new int[]{608}, "BH");
            m46504a(new int[]{609}, "MU");
            m46504a(new int[]{611}, "MA");
            m46504a(new int[]{613}, "DZ");
            m46504a(new int[]{616}, "KE");
            m46504a(new int[]{618}, "CI");
            m46504a(new int[]{619}, "TN");
            m46504a(new int[]{621}, "SY");
            m46504a(new int[]{622}, "EG");
            m46504a(new int[]{624}, "LY");
            m46504a(new int[]{625}, "JO");
            m46504a(new int[]{626}, "IR");
            m46504a(new int[]{627}, "KW");
            m46504a(new int[]{628}, "SA");
            m46504a(new int[]{629}, "AE");
            m46504a(new int[]{640, 649}, "FI");
            m46504a(new int[]{690, 695}, "CN");
            m46504a(new int[]{700, 709}, "NO");
            m46504a(new int[]{729}, "IL");
            m46504a(new int[]{730, 739}, "SE");
            m46504a(new int[]{740}, "GT");
            m46504a(new int[]{741}, "SV");
            m46504a(new int[]{742}, "HN");
            m46504a(new int[]{743}, "NI");
            m46504a(new int[]{744}, "CR");
            m46504a(new int[]{745}, "PA");
            m46504a(new int[]{746}, "DO");
            m46504a(new int[]{750}, "MX");
            m46504a(new int[]{754, 755}, "CA");
            m46504a(new int[]{759}, "VE");
            m46504a(new int[]{760, 769}, "CH");
            m46504a(new int[]{770}, "CO");
            m46504a(new int[]{773}, "UY");
            m46504a(new int[]{775}, "PE");
            m46504a(new int[]{777}, "BO");
            m46504a(new int[]{779}, "AR");
            m46504a(new int[]{780}, "CL");
            m46504a(new int[]{784}, "PY");
            m46504a(new int[]{785}, "PE");
            m46504a(new int[]{786}, "EC");
            m46504a(new int[]{789, TbsMediaPlayer.TbsMediaPlayerListener.MEDIA_INFO_BUFFERING_PERCENTAGE}, "BR");
            m46504a(new int[]{800, 839}, "IT");
            m46504a(new int[]{DatatypeConstants.MIN_TIMEZONE_OFFSET, 849}, "ES");
            m46504a(new int[]{850}, "CU");
            m46504a(new int[]{858}, "SK");
            m46504a(new int[]{859}, "CZ");
            m46504a(new int[]{860}, "YU");
            m46504a(new int[]{865}, "MN");
            m46504a(new int[]{867}, "KP");
            m46504a(new int[]{868, 869}, "TR");
            m46504a(new int[]{870, 879}, "NL");
            m46504a(new int[]{880}, "KR");
            m46504a(new int[]{885}, "TH");
            m46504a(new int[]{888}, "SG");
            m46504a(new int[]{890}, "IN");
            m46504a(new int[]{893}, "VN");
            m46504a(new int[]{896}, "PK");
            m46504a(new int[]{899}, "ID");
            m46504a(new int[]{900, 919}, "AT");
            m46504a(new int[]{930, 939}, "AU");
            m46504a(new int[]{940, 949}, "AZ");
            m46504a(new int[]{955}, "MY");
            m46504a(new int[]{958}, "MO");
        }
    }
}
