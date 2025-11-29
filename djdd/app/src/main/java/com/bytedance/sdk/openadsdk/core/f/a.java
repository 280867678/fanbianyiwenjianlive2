package com.bytedance.sdk.openadsdk.core.f;

import a.b.a.g0;
import a.b.a.h0;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.sdk.openadsdk.DownloadStatusController;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.TTAdDislike;
import com.bytedance.sdk.openadsdk.TTAppDownloadListener;
import com.bytedance.sdk.openadsdk.TTDislikeDialogAbstract;
import com.bytedance.sdk.openadsdk.TTImage;
import com.bytedance.sdk.openadsdk.TTNativeAd;
import com.bytedance.sdk.openadsdk.core.e.j;
import com.bytedance.sdk.openadsdk.core.e.k;
import com.bytedance.sdk.openadsdk.core.m;
import com.bytedance.sdk.openadsdk.core.n;
import com.bytedance.sdk.openadsdk.dislike.b;
import com.bytedance.sdk.openadsdk.f.a.d;
import com.bytedance.sdk.openadsdk.utils.af;
import com.bytedance.sdk.openadsdk.utils.w;
import com.bytedance.sdk.openadsdk.utils.z;
import com.pgl.sys.ces.out.ISdkLite;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

/* compiled from: TTNativeAdImpl.java */
/* loaded from: classes.dex */
public class a implements TTNativeAd {

    /* renamed from: a  reason: collision with root package name */
    private int f2138a;

    /* renamed from: g  reason: collision with root package name */
    protected final m f2139g;

    /* renamed from: h  reason: collision with root package name */
    protected final k f2140h;

    /* renamed from: i  reason: collision with root package name */
    protected final Context f2141i;

    /* renamed from: j  reason: collision with root package name */
    protected TTAdDislike f2142j;

    /* renamed from: k  reason: collision with root package name */
    protected DownloadStatusController f2143k;
    protected int l;

    public a(@g0 Context context, @g0 k kVar, int i2) {
        w.a(kVar, m1346("ʆ\ud843駖ﾚʙ\ud84b駃ﾓʦ\ud847駖ﾞ䳦壟힘ﾑʞ\ud84e駎").intern());
        this.f2140h = kVar;
        this.f2141i = context;
        this.l = i2;
        this.f2139g = new m(this.f2141i, this, kVar, a(i2));
    }

    private String a(int i2) {
        String intern = m1346("ʎ\ud84f駀ﾚʏ\ud847駆ﾠʊ\ud846").intern();
        return i2 != 1 ? i2 != 2 ? (i2 == 5 || i2 != 9) ? intern : m1346("ʏ\ud850駃ﾈʴ\ud843駆").intern() : m1346("ʂ\ud84c駖ﾚʙ\ud843駁ﾋʂ\ud84d駌").intern() : m1346("ʉ\ud843駌ﾑʎ\ud850駽ﾞʏ").intern();
    }

    private List<View> a(List<View> list, List<View> list2) {
        LinkedList linkedList = new LinkedList();
        if (list != null && !list.isEmpty()) {
            int size = list.size();
            for (int i2 = 0; i2 < size; i2++) {
                linkedList.add(list.get(i2));
            }
        }
        if (list2 != null && !list2.isEmpty()) {
            int size2 = list2.size();
            for (int i3 = 0; i3 < size2; i3++) {
                linkedList.add(list2.get(i3));
            }
        }
        return linkedList;
    }

    /* renamed from: ًًًٌٌٍٍٍََُُُُِّّّّْٜٕٟٕٟٖٟٔٗٙٞٔٔٛٓٙٛ٘ٓٛ  reason: not valid java name and contains not printable characters */
    private static int m1345(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1122048499);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًٌٌٍَُِِِّْْْٜٜٕٕٟٕٜٜٚٓ٘ٛٗٓ٘٘ٚٝٚٓ٘ٛٞٚ٘ٓ  reason: not valid java name and contains not printable characters */
    private static String m1346(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 747));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 55330));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 39330));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    @Override // com.bytedance.sdk.openadsdk.TTNativeAd
    public Bitmap getAdLogo() {
        return BitmapFactory.decodeResource(this.f2141i.getResources(), z.d(n.a(), m1346("ʟ\ud856駽ﾞʏ\ud87d駎ﾐʌ\ud84d駽ﾌʆ\ud843駎ﾓ").intern()));
    }

    @Override // com.bytedance.sdk.openadsdk.TTNativeAd
    public View getAdView() {
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.TTNativeAd
    public int getAppCommentNum() {
        if (this.f2140h.H() != null) {
            return this.f2140h.H().f();
        }
        return 0;
    }

    @Override // com.bytedance.sdk.openadsdk.TTNativeAd
    public int getAppScore() {
        if (this.f2140h.H() != null) {
            return this.f2140h.H().e();
        }
        return 0;
    }

    @Override // com.bytedance.sdk.openadsdk.TTNativeAd
    public int getAppSize() {
        if (this.f2140h.H() != null) {
            return this.f2140h.H().g();
        }
        return 0;
    }

    @Override // com.bytedance.sdk.openadsdk.TTNativeAd
    public String getButtonText() {
        return this.f2140h.F();
    }

    @Override // com.bytedance.sdk.openadsdk.TTNativeAd
    public String getDescription() {
        if (!TextUtils.isEmpty(this.f2140h.D())) {
            return this.f2140h.D();
        }
        return this.f2140h.E();
    }

    @Override // com.bytedance.sdk.openadsdk.TTNativeAd
    public TTAdDislike getDislikeDialog(Activity activity) {
        if (this.f2142j == null) {
            a(activity);
        }
        return this.f2142j;
    }

    @Override // com.bytedance.sdk.openadsdk.TTNativeAd
    public DownloadStatusController getDownloadStatusController() {
        m mVar;
        final com.bytedance.sdk.openadsdk.downloadnew.core.a a2;
        if (!(this.f2143k != null || (mVar = this.f2139g) == null || (a2 = mVar.a()) == null)) {
            this.f2143k = new DownloadStatusController() { // from class: com.bytedance.sdk.openadsdk.core.f.a.2
                /* renamed from: ًٌٌٌٍٍََُِِّّْْْٟٕٜٖٜٝٞٚٗٞٞٓٗٓٞٙٚٔٚٞٓٗ٘ٛ  reason: not valid java name and contains not printable characters */
                private static String m1349(String str) {
                    StringBuilder sb = new StringBuilder();
                    char[] charArray = str.toCharArray();
                    for (int i2 = 0; i2 < charArray.length; i2++) {
                        switch (i2 % 4) {
                            case 0:
                                sb.append((char) (charArray[i2] ^ 49734));
                                break;
                            case 1:
                                sb.append((char) (charArray[i2] ^ 26429));
                                break;
                            case 2:
                                sb.append((char) (charArray[i2] ^ 9286));
                                break;
                            default:
                                sb.append((char) (charArray[i2] ^ 65535));
                                break;
                        }
                    }
                    return sb.toString();
                }

                /* renamed from: ٌٌٌٌٍُِِِّّٜٕٜٕٕٜٜٜٕٟٖٕٙٚٔٙ٘ٝٗٝٚٙٚٚٙٝٝ٘ٛ  reason: not valid java name and contains not printable characters */
                private static int m1350(int i2) {
                    int[] iArr = new int[4];
                    iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                    iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                    iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                    iArr[0] = i2 & ISdkLite.REGION_UNSET;
                    for (int i3 = 0; i3 < iArr.length; i3++) {
                        iArr[i3] = iArr[i3] ^ (-228344761);
                    }
                    return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
                }

                @Override // com.bytedance.sdk.openadsdk.DownloadStatusController
                public void cancelDownload() {
                    a2.g();
                }

                @Override // com.bytedance.sdk.openadsdk.DownloadStatusController
                public void changeDownloadStatus() {
                    a2.f();
                }
            };
        }
        return this.f2143k;
    }

    @Override // com.bytedance.sdk.openadsdk.TTNativeAd
    public List<FilterWord> getFilterWords() {
        k kVar = this.f2140h;
        if (kVar == null) {
            return null;
        }
        return kVar.L();
    }

    @Override // com.bytedance.sdk.openadsdk.TTNativeAd
    public TTImage getIcon() {
        if (this.f2140h.w() == null) {
            return null;
        }
        return j.a(this.f2140h.w());
    }

    @Override // com.bytedance.sdk.openadsdk.TTNativeAd
    public List<TTImage> getImageList() {
        ArrayList arrayList = new ArrayList();
        if (this.f2140h.z() != null && !this.f2140h.z().isEmpty()) {
            for (j jVar : this.f2140h.z()) {
                arrayList.add(j.a(jVar));
            }
        }
        return arrayList;
    }

    @Override // com.bytedance.sdk.openadsdk.TTNativeAd
    public int getImageMode() {
        k kVar = this.f2140h;
        if (kVar == null) {
            return -1;
        }
        return kVar.K();
    }

    @Override // com.bytedance.sdk.openadsdk.TTNativeAd
    public int getInteractionType() {
        k kVar = this.f2140h;
        if (kVar == null) {
            return -1;
        }
        return kVar.v();
    }

    @Override // com.bytedance.sdk.openadsdk.TTNativeAd
    public Map<String, Object> getMediaExtraInfo() {
        k kVar = this.f2140h;
        if (kVar != null) {
            return kVar.R();
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.TTNativeAd
    public String getSource() {
        return this.f2140h.u();
    }

    @Override // com.bytedance.sdk.openadsdk.TTNativeAd
    public String getTitle() {
        if (this.f2140h.H() != null && !TextUtils.isEmpty(this.f2140h.H().c())) {
            return this.f2140h.H().c();
        }
        if (!TextUtils.isEmpty(getSource())) {
            return getSource();
        }
        return this.f2140h.D();
    }

    @Override // com.bytedance.sdk.openadsdk.TTNativeAd
    public TTImage getVideoCoverImage() {
        k kVar = this.f2140h;
        if (kVar == null || kVar.t() == null) {
            return null;
        }
        return new TTImage(this.f2140h.t().a(), this.f2140h.t().b(), this.f2140h.t().f());
    }

    @Override // com.bytedance.sdk.openadsdk.TTNativeAd
    public void registerViewForInteraction(@g0 ViewGroup viewGroup, @g0 View view, TTNativeAd.AdInteractionListener adInteractionListener) {
        w.a(viewGroup, m1346("ʈ\ud84d駌ﾋʊ\ud84b駌ﾚʙ阯ᥟ뇅ʅ\ud857駎ﾓ").intern());
        w.a(view, m1346("ʈ\ud84e駋ﾜʀ\ud874駋ﾚʜ阯ᥟ뇅ʅ\ud857駎ﾓ").intern());
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(view);
        registerViewForInteraction(viewGroup, arrayList, null, adInteractionListener);
    }

    @Override // com.bytedance.sdk.openadsdk.TTNativeAd
    public void setActivityForDownloadApp(@g0 Activity activity) {
        if (activity != null) {
            this.f2139g.a(activity);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.TTNativeAd
    public void setDownloadListener(TTAppDownloadListener tTAppDownloadListener) {
        w.a(tTAppDownloadListener, m1346("ʏ\ud84d駕ﾑʇ\ud84d駃ﾛʧ\ud84b駑ﾋʎ\ud84c駇ﾍ䳦壟힘ﾑʞ\ud84e駎").intern());
        this.f2139g.a(tTAppDownloadListener);
    }

    @Override // com.bytedance.sdk.openadsdk.TTNativeAd
    public TTAdDislike getDislikeDialog(final TTDislikeDialogAbstract tTDislikeDialogAbstract) {
        if (tTDislikeDialogAbstract != null) {
            tTDislikeDialogAbstract.setMaterialMeta(this.f2140h);
            return new TTAdDislike() { // from class: com.bytedance.sdk.openadsdk.core.f.a.1
                /* renamed from: ًٌٌٍَُُِّّّْْٖٖٖٜٟٟٟٟٖٟٓ٘ٓٗٗٛٚٝٝٓٝٞٙٗٙٙٙ  reason: not valid java name and contains not printable characters */
                private static String m1347(String str) {
                    StringBuilder sb = new StringBuilder();
                    char[] charArray = str.toCharArray();
                    for (int i2 = 0; i2 < charArray.length; i2++) {
                        switch (i2 % 4) {
                            case 0:
                                sb.append((char) (charArray[i2] ^ 53901));
                                break;
                            case 1:
                                sb.append((char) (charArray[i2] ^ 24578));
                                break;
                            case 2:
                                sb.append((char) (charArray[i2] ^ '@'));
                                break;
                            default:
                                sb.append((char) (charArray[i2] ^ 65535));
                                break;
                        }
                    }
                    return sb.toString();
                }

                /* renamed from: ًًًٌٌَُُُُُِِّّّّْْْْْْٖٖٟ٘ٚٔٗٝٝ٘ٝٞٔٗٞٗٓ  reason: not valid java name and contains not printable characters */
                private static int m1348(int i2) {
                    int[] iArr = new int[4];
                    iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                    iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                    iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                    iArr[0] = i2 & ISdkLite.REGION_UNSET;
                    for (int i3 = 0; i3 < iArr.length; i3++) {
                        iArr[i3] = iArr[i3] ^ 549864680;
                    }
                    return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
                }

                @Override // com.bytedance.sdk.openadsdk.TTAdDislike
                public void setDislikeInteractionCallback(TTAdDislike.DislikeInteractionCallback dislikeInteractionCallback) {
                }

                @Override // com.bytedance.sdk.openadsdk.TTAdDislike
                public void showDislikeDialog() {
                    if ((tTDislikeDialogAbstract.getContext() instanceof Activity) && !((Activity) tTDislikeDialogAbstract.getContext()).isFinishing()) {
                        tTDislikeDialogAbstract.show();
                    }
                }
            };
        }
        throw new IllegalArgumentException(m1346("ʏ\ud84b駃ﾓʄ\ud845馂ﾖʘ\ud802駌ﾊʇ\ud84e馎\uffdfʛ\ud84e駇ﾞʘ\ud847馂ﾜʃ\ud847駁ﾔ").intern());
    }

    @Override // com.bytedance.sdk.openadsdk.TTNativeAd
    public void registerViewForInteraction(@g0 ViewGroup viewGroup, @g0 List<View> list, @h0 List<View> list2, TTNativeAd.AdInteractionListener adInteractionListener) {
        w.a(viewGroup, m1346("ʈ\ud84d駌ﾋʊ\ud84b駌ﾚʙ阯ᥟ뇅ʅ\ud857駎ﾓ").intern());
        w.a(list, m1346("ʈ\ud84e駋ﾜʀ\ud874駋ﾚʜ阯ᥟ뇅ʅ\ud857駎ﾓ").intern());
        w.a(list.size() > 0, m1346("ʈ\ud84e駋ﾜʀ\ud874駋ﾚʜ\ud851ﳒ渰崮䁙삅녱禢隬馓").intern());
        registerViewForInteraction(viewGroup, list, list2, null, adInteractionListener);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v2, types: [android.content.Context] */
    private void a(Activity activity) {
        Context context = this.f2141i;
        Activity activity2 = activity;
        if (context instanceof Activity) {
            activity2 = activity;
            if (!((Activity) context).isFinishing()) {
                activity2 = this.f2141i;
            }
        }
        this.f2142j = new b(activity2, this.f2140h);
    }

    @Override // com.bytedance.sdk.openadsdk.TTNativeAd
    public void registerViewForInteraction(@g0 ViewGroup viewGroup, @g0 List<View> list, @h0 List<View> list2, @h0 View view, TTNativeAd.AdInteractionListener adInteractionListener) {
        w.a(viewGroup, m1346("ʈ\ud84d駌ﾋʊ\ud84b駌ﾚʙ阯ᥟ뇅ʅ\ud857駎ﾓ").intern());
        w.a(list, m1346("ʈ\ud84e駋ﾜʀ\ud874駋ﾚʜ阯ᥟ뇅ʅ\ud857駎ﾓ").intern());
        boolean z = true;
        w.a(list.size() > 0, m1346("ʈ\ud84e駋ﾜʀ\ud874駋ﾚʜ\ud851ﳒ渰崮䁙삅녱禢隬馓").intern());
        if (list2 == null || list2.size() <= 0) {
            z = false;
        }
        a(z);
        if (a()) {
            list2 = a(list, list2);
        }
        this.f2139g.a(viewGroup, list, list2, view, adInteractionListener);
    }

    private void a(boolean z) {
        d c2 = d.b().a(this.l).c(String.valueOf(af.d(this.f2140h.J())));
        if (z) {
            com.bytedance.sdk.openadsdk.f.a.a().i(c2);
        } else {
            com.bytedance.sdk.openadsdk.f.a.a().j(c2);
        }
    }

    private boolean a() {
        k kVar = this.f2140h;
        if (kVar == null || kVar.v() == 5) {
            return false;
        }
        if (this.f2138a == 0) {
            this.f2138a = af.d(this.f2140h.J());
        }
        return n.h().d(this.f2138a) == 1;
    }
}
