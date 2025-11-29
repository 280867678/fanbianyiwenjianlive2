package com.google.zxing.p253d;

import com.google.zxing.client.result.ExpandedProductParsedResult;
import com.niming.weipa.p298ui.record_video.SelectVideoCoverActivity;
import com.yalantis.ucrop.view.CropImageView;
import java.util.ArrayList;
import java.util.List;
import tv.danmaku.ijk.media.player.IMediaPlayer;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* renamed from: com.google.zxing.d.m */
/* loaded from: classes2.dex */
final class EANManufacturerOrgSupport {

    /* renamed from: a */
    private final List<int[]> f26127a = new ArrayList();

    /* renamed from: b */
    private final List<String> f26128b = new ArrayList();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public String m15456a(String str) {
        int[] iArr;
        int i;
        m15457a();
        int parseInt = Integer.parseInt(str.substring(0, 3));
        int size = this.f26127a.size();
        for (int i2 = 0; i2 < size && parseInt >= (i = (iArr = this.f26127a.get(i2))[0]); i2++) {
            if (iArr.length != 1) {
                i = iArr[1];
            }
            if (parseInt <= i) {
                return this.f26128b.get(i2);
            }
        }
        return null;
    }

    /* renamed from: a */
    private void m15455a(int[] iArr, String str) {
        this.f26127a.add(iArr);
        this.f26128b.add(str);
    }

    /* renamed from: a */
    private synchronized void m15457a() {
        if (this.f26127a.isEmpty()) {
            m15455a(new int[]{0, 19}, "US/CA");
            m15455a(new int[]{30, 39}, "US");
            m15455a(new int[]{60, 139}, "US/CA");
            m15455a(new int[]{IjkMediaCodecInfo.f37905e, 379}, "FR");
            m15455a(new int[]{380}, "BG");
            m15455a(new int[]{383}, "SI");
            m15455a(new int[]{385}, "HR");
            m15455a(new int[]{387}, "BA");
            m15455a(new int[]{400, 440}, "DE");
            m15455a(new int[]{450, 459}, "JP");
            m15455a(new int[]{460, 469}, "RU");
            m15455a(new int[]{471}, "TW");
            m15455a(new int[]{474}, "EE");
            m15455a(new int[]{475}, "LV");
            m15455a(new int[]{476}, "AZ");
            m15455a(new int[]{477}, "LT");
            m15455a(new int[]{478}, "UZ");
            m15455a(new int[]{479}, "LK");
            m15455a(new int[]{480}, "PH");
            m15455a(new int[]{481}, "BY");
            m15455a(new int[]{482}, "UA");
            m15455a(new int[]{484}, "MD");
            m15455a(new int[]{485}, "AM");
            m15455a(new int[]{486}, "GE");
            m15455a(new int[]{487}, "KZ");
            m15455a(new int[]{489}, "HK");
            m15455a(new int[]{490, 499}, "JP");
            m15455a(new int[]{CropImageView.f35066b, 509}, "GB");
            m15455a(new int[]{520}, "GR");
            m15455a(new int[]{528}, ExpandedProductParsedResult.f25840b);
            m15455a(new int[]{529}, "CY");
            m15455a(new int[]{531}, "MK");
            m15455a(new int[]{535}, "MT");
            m15455a(new int[]{539}, "IE");
            m15455a(new int[]{540, 549}, "BE/LU");
            m15455a(new int[]{560}, "PT");
            m15455a(new int[]{569}, "IS");
            m15455a(new int[]{570, 579}, "DK");
            m15455a(new int[]{590}, "PL");
            m15455a(new int[]{594}, "RO");
            m15455a(new int[]{599}, "HU");
            m15455a(new int[]{600, 601}, "ZA");
            m15455a(new int[]{603}, "GH");
            m15455a(new int[]{608}, "BH");
            m15455a(new int[]{609}, "MU");
            m15455a(new int[]{611}, "MA");
            m15455a(new int[]{613}, "DZ");
            m15455a(new int[]{616}, "KE");
            m15455a(new int[]{618}, "CI");
            m15455a(new int[]{619}, "TN");
            m15455a(new int[]{621}, "SY");
            m15455a(new int[]{622}, "EG");
            m15455a(new int[]{624}, "LY");
            m15455a(new int[]{625}, "JO");
            m15455a(new int[]{626}, "IR");
            m15455a(new int[]{627}, "KW");
            m15455a(new int[]{628}, "SA");
            m15455a(new int[]{629}, "AE");
            m15455a(new int[]{640, 649}, "FI");
            m15455a(new int[]{690, 695}, "CN");
            m15455a(new int[]{700, 709}, "NO");
            m15455a(new int[]{729}, "IL");
            m15455a(new int[]{730, 739}, "SE");
            m15455a(new int[]{740}, "GT");
            m15455a(new int[]{741}, "SV");
            m15455a(new int[]{742}, "HN");
            m15455a(new int[]{743}, "NI");
            m15455a(new int[]{744}, "CR");
            m15455a(new int[]{745}, "PA");
            m15455a(new int[]{746}, "DO");
            m15455a(new int[]{750}, "MX");
            m15455a(new int[]{754, 755}, "CA");
            m15455a(new int[]{759}, "VE");
            m15455a(new int[]{760, 769}, "CH");
            m15455a(new int[]{770}, "CO");
            m15455a(new int[]{773}, "UY");
            m15455a(new int[]{775}, "PE");
            m15455a(new int[]{777}, "BO");
            m15455a(new int[]{779}, "AR");
            m15455a(new int[]{780}, "CL");
            m15455a(new int[]{784}, "PY");
            m15455a(new int[]{785}, "PE");
            m15455a(new int[]{786}, "EC");
            m15455a(new int[]{789, 790}, "BR");
            m15455a(new int[]{800, 839}, "IT");
            m15455a(new int[]{840, 849}, "ES");
            m15455a(new int[]{850}, "CU");
            m15455a(new int[]{858}, "SK");
            m15455a(new int[]{859}, "CZ");
            m15455a(new int[]{860}, "YU");
            m15455a(new int[]{865}, "MN");
            m15455a(new int[]{867}, "KP");
            m15455a(new int[]{868, 869}, "TR");
            m15455a(new int[]{870, 879}, "NL");
            m15455a(new int[]{880}, "KR");
            m15455a(new int[]{885}, "TH");
            m15455a(new int[]{888}, "SG");
            m15455a(new int[]{890}, "IN");
            m15455a(new int[]{893}, "VN");
            m15455a(new int[]{896}, "PK");
            m15455a(new int[]{899}, "ID");
            m15455a(new int[]{IMediaPlayer.f37878H, 919}, "AT");
            m15455a(new int[]{930, 939}, "AU");
            m15455a(new int[]{940, SelectVideoCoverActivity.f31803a}, "AZ");
            m15455a(new int[]{955}, "MY");
            m15455a(new int[]{958}, "MO");
        }
    }
}
