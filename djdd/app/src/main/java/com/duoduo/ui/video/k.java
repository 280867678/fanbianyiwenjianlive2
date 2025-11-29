package com.duoduo.ui.video;

import android.support.v4.app.FragmentActivity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.TextView;
import com.duoduo.data.model.Video;
import com.duoduo.data.model.r;
import com.duoduo.util.h;
import com.pgl.sys.ces.out.ISdkLite;
import com.shoujiduoduo.dj.R;
import java.io.File;
import java.util.List;

/* compiled from: SelVideoAdapter.java */
/* loaded from: classes.dex */
class k extends d.e.d.h1.b<Video> {

    /* renamed from: e  reason: collision with root package name */
    private int f4294e = -1;

    /* renamed from: f  reason: collision with root package name */
    public boolean f4295f = true;

    /* compiled from: SelVideoAdapter.java */
    /* loaded from: classes.dex */
    static /* synthetic */ class a {
        /* renamed from: ٌٌٌٌٍٍٍََُِِّّّّّْٕٟٕٖٖٖٟٜٖٜٞٓٙٝ٘ٓٞٝٚٚ٘ٞ  reason: not valid java name and contains not printable characters */
        private static String m3363(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 5628));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 51912));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 46279));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًٌٌٍُُُْٖٟٟٜٖٕٖٗٛٙٛ٘٘ٛ٘ٛٝٙٝٔٗٙٞٝٔٓٗٝٓٔٔ  reason: not valid java name and contains not printable characters */
        private static int m3364(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 889159555;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: SelVideoAdapter.java */
    /* loaded from: classes.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        ImageView f4296a;

        /* renamed from: b  reason: collision with root package name */
        TextView f4297b;

        /* renamed from: c  reason: collision with root package name */
        RadioButton f4298c;

        /* renamed from: d  reason: collision with root package name */
        View f4299d;

        private b() {
        }

        /* renamed from: ًًٌََََُِِِْْْْٕٖٖٕٖٕٜٟٕٔٙٓٝٞٗٔٞٙٙٔٔٓ٘ٚٗ  reason: not valid java name and contains not printable characters */
        private static int m3365(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 1506316374;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًًًٌٌٍٍٍٍََُِّْْٟٕٜٜٜٜٟٜٔٙٙٙ٘ٛٓٚٞٗٙٚٞٙٓٛ  reason: not valid java name and contains not printable characters */
        private static String m3366(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 23218));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 28182));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 27358));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* synthetic */ b(a aVar) {
            this();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public k(FragmentActivity fragmentActivity) {
        super(fragmentActivity);
    }

    private void a(int i2, b bVar, Video video) {
        try {
            com.duoduo.util.u0.b.a(new File(video.r), bVar.f4296a);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        if (this.f4295f) {
            if (d.e.b.g.k.a().e(m3361("Ⱒ铈칡ﾐⰖ铜침ﾛⰡ铑칩ﾚⰘ").intern(), video.u)) {
                bVar.f4297b.setVisibility(0);
            } else {
                bVar.f4297b.setVisibility(8);
            }
            r rVar = d.e.b.a.CurSelUploadSong;
            if (rVar == null || rVar.f3687a != video.f3577a) {
                bVar.f4298c.setChecked(false);
            } else {
                bVar.f4298c.setChecked(true);
            }
            bVar.f4298c.setTag(Integer.valueOf(i2));
            return;
        }
        bVar.f4297b.setVisibility(8);
        bVar.f4298c.setVisibility(8);
    }

    /* renamed from: ًًًٍٍََُُُِّّّْٖٕٖٕٕٕٜ٘ٝٞٞٓ٘ٛٛٗٔ٘٘ٝٔٚٛٝٙ  reason: not valid java name and contains not printable characters */
    private static String m3361(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 11383));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 38072));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 52749));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ٌَِْْْْٜٜٕٜٜٜٕٖٓٔٛٔ٘ٚٓٝ٘ٔٙٚٚٞٔٓٝٚ٘ٓٙٝٗٞٚ  reason: not valid java name and contains not printable characters */
    private static int m3362(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1590418771;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // d.e.d.h1.b
    public void b(List<Video> list) {
        List<T> list2;
        if (list == 0 || (list2 = this.f8638b) == 0) {
            this.f8638b = list;
        } else {
            list2.addAll(list);
        }
        d();
    }

    @Override // d.e.d.h1.b, android.widget.Adapter
    public View getView(int i2, View view, ViewGroup viewGroup) {
        b bVar;
        Video item = getItem(i2);
        if (view == null) {
            view = this.f8639c.getLayoutInflater().inflate(m3362(744444809), viewGroup, false);
            bVar = new b(null);
            bVar.f4296a = (ImageView) view.findViewById(R.id.list_video_cover);
            int i3 = h.WIDTH / 3;
            bVar.f4296a.getLayoutParams().width = i3;
            bVar.f4296a.getLayoutParams().height = i3;
            bVar.f4296a.requestLayout();
            bVar.f4297b = (TextView) view.findViewById(R.id.list_video_state);
            bVar.f4298c = (RadioButton) view.findViewById(R.id.list_video_select);
            bVar.f4299d = view;
            view.setTag(bVar);
        } else {
            bVar = (b) view.getTag();
        }
        a(i2, bVar, item);
        return view;
    }

    @Override // android.widget.BaseAdapter, android.widget.ListAdapter
    public boolean isEnabled(int i2) {
        if (i2 == this.f4294e) {
            return false;
        }
        return super.isEnabled(i2);
    }
}
