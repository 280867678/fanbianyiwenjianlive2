package com.google.zxing.p233d;

import com.google.zxing.client.result.ExpandedProductParsedResult;
import com.yalantis.ucrop.view.CropImageView;
import java.util.ArrayList;
import java.util.List;
import tv.danmaku.ijk.media.player.IMediaPlayer;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* renamed from: com.google.zxing.d.m */
/* loaded from: classes.dex */
final class EANManufacturerOrgSupport {

    /* renamed from: a */
    private final List<int[]> f24101a = new ArrayList();

    /* renamed from: b */
    private final List<String> f24102b = new ArrayList();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public String m12871a(String str) {
        int[] iArr;
        int i;
        m12872a();
        int parseInt = Integer.parseInt(str.substring(0, 3));
        int size = this.f24101a.size();
        for (int i2 = 0; i2 < size && parseInt >= (i = (iArr = this.f24101a.get(i2))[0]); i2++) {
            if (iArr.length != 1) {
                i = iArr[1];
            }
            if (parseInt <= i) {
                return this.f24102b.get(i2);
            }
        }
        return null;
    }

    /* renamed from: a */
    private void m12870a(int[] iArr, String str) {
        this.f24101a.add(iArr);
        this.f24102b.add(str);
    }

    /* renamed from: a */
    private synchronized void m12872a() {
        if (this.f24101a.isEmpty()) {
            m12870a(new int[]{0, 19}, "US/CA");
            m12870a(new int[]{30, 39}, "US");
            m12870a(new int[]{60, 139}, "US/CA");
            m12870a(new int[]{IjkMediaCodecInfo.f34387e, 379}, "FR");
            m12870a(new int[]{380}, "BG");
            m12870a(new int[]{383}, "SI");
            m12870a(new int[]{385}, "HR");
            m12870a(new int[]{387}, "BA");
            m12870a(new int[]{400, 440}, "DE");
            m12870a(new int[]{450, 459}, "JP");
            m12870a(new int[]{460, 469}, "RU");
            m12870a(new int[]{471}, "TW");
            m12870a(new int[]{474}, "EE");
            m12870a(new int[]{475}, "LV");
            m12870a(new int[]{476}, "AZ");
            m12870a(new int[]{477}, "LT");
            m12870a(new int[]{478}, "UZ");
            m12870a(new int[]{479}, "LK");
            m12870a(new int[]{480}, "PH");
            m12870a(new int[]{481}, "BY");
            m12870a(new int[]{482}, "UA");
            m12870a(new int[]{484}, "MD");
            m12870a(new int[]{485}, "AM");
            m12870a(new int[]{486}, "GE");
            m12870a(new int[]{487}, "KZ");
            m12870a(new int[]{489}, "HK");
            m12870a(new int[]{490, 499}, "JP");
            m12870a(new int[]{CropImageView.f31440b, 509}, "GB");
            m12870a(new int[]{520}, "GR");
            m12870a(new int[]{528}, ExpandedProductParsedResult.f23814b);
            m12870a(new int[]{529}, "CY");
            m12870a(new int[]{531}, "MK");
            m12870a(new int[]{535}, "MT");
            m12870a(new int[]{539}, "IE");
            m12870a(new int[]{540, 549}, "BE/LU");
            m12870a(new int[]{560}, "PT");
            m12870a(new int[]{569}, "IS");
            m12870a(new int[]{570, 579}, "DK");
            m12870a(new int[]{590}, "PL");
            m12870a(new int[]{594}, "RO");
            m12870a(new int[]{599}, "HU");
            m12870a(new int[]{IjkMediaCodecInfo.f34386d, 601}, "ZA");
            m12870a(new int[]{603}, "GH");
            m12870a(new int[]{608}, "BH");
            m12870a(new int[]{609}, "MU");
            m12870a(new int[]{611}, "MA");
            m12870a(new int[]{613}, "DZ");
            m12870a(new int[]{616}, "KE");
            m12870a(new int[]{618}, "CI");
            m12870a(new int[]{619}, "TN");
            m12870a(new int[]{621}, "SY");
            m12870a(new int[]{622}, "EG");
            m12870a(new int[]{624}, "LY");
            m12870a(new int[]{625}, "JO");
            m12870a(new int[]{626}, "IR");
            m12870a(new int[]{627}, "KW");
            m12870a(new int[]{628}, "SA");
            m12870a(new int[]{629}, "AE");
            m12870a(new int[]{640, 649}, "FI");
            m12870a(new int[]{690, 695}, "CN");
            m12870a(new int[]{700, 709}, "NO");
            m12870a(new int[]{729}, "IL");
            m12870a(new int[]{730, 739}, "SE");
            m12870a(new int[]{740}, "GT");
            m12870a(new int[]{741}, "SV");
            m12870a(new int[]{742}, "HN");
            m12870a(new int[]{743}, "NI");
            m12870a(new int[]{744}, "CR");
            m12870a(new int[]{745}, "PA");
            m12870a(new int[]{746}, "DO");
            m12870a(new int[]{750}, "MX");
            m12870a(new int[]{754, 755}, "CA");
            m12870a(new int[]{759}, "VE");
            m12870a(new int[]{760, 769}, "CH");
            m12870a(new int[]{770}, "CO");
            m12870a(new int[]{773}, "UY");
            m12870a(new int[]{775}, "PE");
            m12870a(new int[]{777}, "BO");
            m12870a(new int[]{779}, "AR");
            m12870a(new int[]{780}, "CL");
            m12870a(new int[]{784}, "PY");
            m12870a(new int[]{785}, "PE");
            m12870a(new int[]{786}, "EC");
            m12870a(new int[]{789, 790}, "BR");
            m12870a(new int[]{800, 839}, "IT");
            m12870a(new int[]{840, 849}, "ES");
            m12870a(new int[]{850}, "CU");
            m12870a(new int[]{858}, "SK");
            m12870a(new int[]{859}, "CZ");
            m12870a(new int[]{860}, "YU");
            m12870a(new int[]{865}, "MN");
            m12870a(new int[]{867}, "KP");
            m12870a(new int[]{868, 869}, "TR");
            m12870a(new int[]{870, 879}, "NL");
            m12870a(new int[]{880}, "KR");
            m12870a(new int[]{885}, "TH");
            m12870a(new int[]{888}, "SG");
            m12870a(new int[]{890}, "IN");
            m12870a(new int[]{893}, "VN");
            m12870a(new int[]{896}, "PK");
            m12870a(new int[]{899}, "ID");
            m12870a(new int[]{IMediaPlayer.f34360H, 919}, "AT");
            m12870a(new int[]{930, 939}, "AU");
            m12870a(new int[]{940, 949}, "AZ");
            m12870a(new int[]{955}, "MY");
            m12870a(new int[]{958}, "MO");
        }
    }
}
