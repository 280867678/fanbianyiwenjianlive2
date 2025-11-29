package p067e.p170j.p222b.p235s;

import com.luck.picture.lib.adapter.PictureImageGridAdapter;
import com.shuyu.gsyvideoplayer.utils.NeuQuant;
import com.tencent.smtt.sdk.TbsListener;
import com.tencent.smtt.sdk.TbsMediaPlayer;
import com.yalantis.ucrop.UCropMulti;
import java.util.ArrayList;
import java.util.List;

/* renamed from: e.j.b.s.l */
/* loaded from: classes.dex */
public final class EANManufacturerOrgSupport {

    /* renamed from: a */
    public final List<int[]> f16868a = new ArrayList();

    /* renamed from: b */
    public final List<String> f16869b = new ArrayList();

    /* renamed from: a */
    public String m5494a(String str) {
        int[] iArr;
        int i;
        m5495a();
        int parseInt = Integer.parseInt(str.substring(0, 3));
        int size = this.f16868a.size();
        for (int i2 = 0; i2 < size && parseInt >= (i = (iArr = this.f16868a.get(i2))[0]); i2++) {
            if (iArr.length != 1) {
                i = iArr[1];
            }
            if (parseInt <= i) {
                return this.f16869b.get(i2);
            }
        }
        return null;
    }

    /* renamed from: a */
    public final void m5493a(int[] iArr, String str) {
        this.f16868a.add(iArr);
        this.f16869b.add(str);
    }

    /* renamed from: a */
    public final synchronized void m5495a() {
        if (this.f16868a.isEmpty()) {
            m5493a(new int[]{0, 19}, "US/CA");
            m5493a(new int[]{30, 39}, "US");
            m5493a(new int[]{60, 139}, "US/CA");
            m5493a(new int[]{300, 379}, "FR");
            m5493a(new int[]{380}, "BG");
            m5493a(new int[]{383}, "SI");
            m5493a(new int[]{385}, "HR");
            m5493a(new int[]{387}, "BA");
            m5493a(new int[]{400, 440}, "DE");
            m5493a(new int[]{PictureImageGridAdapter.DURATION, 459}, "JP");
            m5493a(new int[]{460, 469}, "RU");
            m5493a(new int[]{471}, "TW");
            m5493a(new int[]{474}, "EE");
            m5493a(new int[]{475}, "LV");
            m5493a(new int[]{476}, "AZ");
            m5493a(new int[]{477}, "LT");
            m5493a(new int[]{478}, "UZ");
            m5493a(new int[]{479}, "LK");
            m5493a(new int[]{480}, "PH");
            m5493a(new int[]{481}, "BY");
            m5493a(new int[]{482}, "UA");
            m5493a(new int[]{484}, "MD");
            m5493a(new int[]{485}, "AM");
            m5493a(new int[]{486}, "GE");
            m5493a(new int[]{NeuQuant.prime3}, "KZ");
            m5493a(new int[]{489}, "HK");
            m5493a(new int[]{490, NeuQuant.prime1}, "JP");
            m5493a(new int[]{500, TbsListener.ErrorCode.INFO_CODE_FILEREADER_OPENFILEREADER_FILEPATHISNULL}, "GB");
            m5493a(new int[]{520}, "GR");
            m5493a(new int[]{528}, "LB");
            m5493a(new int[]{529}, "CY");
            m5493a(new int[]{531}, "MK");
            m5493a(new int[]{535}, "MT");
            m5493a(new int[]{539}, "IE");
            m5493a(new int[]{540, 549}, "BE/LU");
            m5493a(new int[]{560}, "PT");
            m5493a(new int[]{569}, "IS");
            m5493a(new int[]{570, 579}, "DK");
            m5493a(new int[]{590}, "PL");
            m5493a(new int[]{594}, "RO");
            m5493a(new int[]{599}, "HU");
            m5493a(new int[]{600, 601}, "ZA");
            m5493a(new int[]{603}, "GH");
            m5493a(new int[]{608}, "BH");
            m5493a(new int[]{UCropMulti.REQUEST_MULTI_CROP}, "MU");
            m5493a(new int[]{611}, "MA");
            m5493a(new int[]{613}, "DZ");
            m5493a(new int[]{616}, "KE");
            m5493a(new int[]{618}, "CI");
            m5493a(new int[]{619}, "TN");
            m5493a(new int[]{621}, "SY");
            m5493a(new int[]{622}, "EG");
            m5493a(new int[]{624}, "LY");
            m5493a(new int[]{625}, "JO");
            m5493a(new int[]{626}, "IR");
            m5493a(new int[]{627}, "KW");
            m5493a(new int[]{628}, "SA");
            m5493a(new int[]{629}, "AE");
            m5493a(new int[]{640, 649}, "FI");
            m5493a(new int[]{690, 695}, "CN");
            m5493a(new int[]{700, 709}, "NO");
            m5493a(new int[]{729}, "IL");
            m5493a(new int[]{730, 739}, "SE");
            m5493a(new int[]{740}, "GT");
            m5493a(new int[]{741}, "SV");
            m5493a(new int[]{742}, "HN");
            m5493a(new int[]{743}, "NI");
            m5493a(new int[]{744}, "CR");
            m5493a(new int[]{745}, "PA");
            m5493a(new int[]{746}, "DO");
            m5493a(new int[]{750}, "MX");
            m5493a(new int[]{754, 755}, "CA");
            m5493a(new int[]{759}, "VE");
            m5493a(new int[]{760, 769}, "CH");
            m5493a(new int[]{770}, "CO");
            m5493a(new int[]{773}, "UY");
            m5493a(new int[]{775}, "PE");
            m5493a(new int[]{777}, "BO");
            m5493a(new int[]{779}, "AR");
            m5493a(new int[]{780}, "CL");
            m5493a(new int[]{784}, "PY");
            m5493a(new int[]{785}, "PE");
            m5493a(new int[]{786}, "EC");
            m5493a(new int[]{789, TbsMediaPlayer.TbsMediaPlayerListener.MEDIA_INFO_BUFFERING_PERCENTAGE}, "BR");
            m5493a(new int[]{800, 839}, "IT");
            m5493a(new int[]{840, 849}, "ES");
            m5493a(new int[]{850}, "CU");
            m5493a(new int[]{858}, "SK");
            m5493a(new int[]{859}, "CZ");
            m5493a(new int[]{860}, "YU");
            m5493a(new int[]{865}, "MN");
            m5493a(new int[]{867}, "KP");
            m5493a(new int[]{868, 869}, "TR");
            m5493a(new int[]{870, 879}, "NL");
            m5493a(new int[]{880}, "KR");
            m5493a(new int[]{885}, "TH");
            m5493a(new int[]{888}, "SG");
            m5493a(new int[]{890}, "IN");
            m5493a(new int[]{893}, "VN");
            m5493a(new int[]{896}, "PK");
            m5493a(new int[]{899}, "ID");
            m5493a(new int[]{900, 919}, "AT");
            m5493a(new int[]{930, 939}, "AU");
            m5493a(new int[]{940, 949}, "AZ");
            m5493a(new int[]{955}, "MY");
            m5493a(new int[]{958}, "MO");
        }
    }
}
