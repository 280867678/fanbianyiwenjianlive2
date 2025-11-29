package com.duoduo.ui.video;

import android.graphics.Color;
import android.support.v4.app.FragmentActivity;
import android.view.ContextMenu;
import android.view.MenuItem;
import android.view.View;
import android.widget.ImageView;
import com.duoduo.data.model.Video;
import com.duoduo.util.g;
import com.duoduo.util.h;
import com.pgl.sys.ces.out.ISdkLite;
import com.shoujiduoduo.dj.R;
import d.e.b.g.q;
import d.e.d.v0.a.c.c;
import java.util.ArrayList;

/* compiled from: UserVideoAdapter.java */
/* loaded from: classes.dex */
public class p extends d.e.d.v0.a.a<Video> implements View.OnCreateContextMenuListener {

    /* renamed from: i  reason: collision with root package name */
    private int f4321i;

    /* renamed from: j  reason: collision with root package name */
    private b f4322j;

    /* compiled from: UserVideoAdapter.java */
    /* loaded from: classes.dex */
    class a implements MenuItem.OnMenuItemClickListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ int f4323a;

        a(int i2) {
            this.f4323a = i2;
        }

        /* renamed from: ًَُُِِّْْْْٕٕٜٟٜٕٜٕٕٝٔٓ٘ٔٓٓٝ٘ٝٗٓٓٚٛٔٓٝٙٚ  reason: not valid java name and contains not printable characters */
        private static String m3411(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 20441));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 8409));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 39112));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًًٍٍٍٍَِِّٜٟٕٕٕٖٟٜٓ٘ٔٙٝٗٗٓٚٚٝٔٔٗٔٝٛٙٓٝٓ  reason: not valid java name and contains not printable characters */
        private static int m3412(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-345888334);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        @Override // android.view.MenuItem.OnMenuItemClickListener
        public boolean onMenuItemClick(MenuItem menuItem) {
            if (p.this.f4322j == null) {
                return true;
            }
            p.this.f4322j.a(menuItem, this.f4323a);
            return true;
        }
    }

    /* compiled from: UserVideoAdapter.java */
    /* loaded from: classes.dex */
    public interface b {
        /* renamed from: ٌٍََُِِِِْْٖٖٜٖٖٟٟٖٗ٘ٗ٘ٙٗٛٙ٘ٔٙٓٔٔٚٔٙ٘ٔٛٛ  reason: not valid java name and contains not printable characters */
        private static String m3413(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 25435));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 44330));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 18430));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًًًٌٌٍٍَُُِّْْٕٖٟٖٜٖٛٞٝٞٓٙٔٚٞٝ٘ٙ٘ٚٞٛٔٓٙ  reason: not valid java name and contains not printable characters */
        private static int m3414(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-921841730);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        void a(MenuItem menuItem, int i2);
    }

    public p(FragmentActivity fragmentActivity) {
        super(fragmentActivity, m3409(-1847398900), new ArrayList());
    }

    /* renamed from: ًًًٌٍََُِِِّّّْْْْٜٟٖٕٞٞٙٞٙٞٚٗٓ٘ٙٓٓ٘ٚٞٗٝ  reason: not valid java name and contains not printable characters */
    private static int m3409(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-436960274);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًٌٌٌَََُِِْْْٜٕٕٟٖٟٓ٘ٙٞٔٝٗٝ٘ٓٔٞ٘ٔٚٙ٘ٚٗٞ  reason: not valid java name and contains not printable characters */
    private static String m3410(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 58341));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 19748));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 24876));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    @Override // android.view.View.OnCreateContextMenuListener
    public void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        contextMenu.add(g.CONTEXT_MENU_OFFLINE).setOnMenuItemClickListener(new a(((Integer) view.getTag()).intValue()));
    }

    public p(FragmentActivity fragmentActivity, int i2) {
        super(fragmentActivity, m3409(-1847398900), new ArrayList());
        this.f4321i = i2;
    }

    public void a(b bVar) {
        this.f4322j = bVar;
    }

    public void a(c cVar, Video video, int i2) {
        ImageView imageView = (ImageView) cVar.c(R.id.list_video_cover);
        int i3 = h.WIDTH / 3;
        imageView.getLayoutParams().width = i3;
        imageView.getLayoutParams().height = i3;
        imageView.requestLayout();
        String f2 = video.f();
        imageView.setBackgroundColor(Color.parseColor(video.f3587k));
        com.duoduo.util.u0.b.a(f2, imageView);
        cVar.C().setTag(Integer.valueOf(i2));
    }

    @Override // d.e.d.v0.a.b
    public void a(c cVar, View view) {
        super.a(cVar, view);
        if (q.k().f8059c != null && q.k().f8059c.f3717a == this.f4321i) {
            view.setOnCreateContextMenuListener(this);
        }
    }
}
