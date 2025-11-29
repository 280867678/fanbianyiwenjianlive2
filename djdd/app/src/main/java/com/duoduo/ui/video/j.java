package com.duoduo.ui.video;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.GridView;
import android.widget.ListAdapter;
import android.widget.TextView;
import com.duoduo.data.model.Video;
import com.duoduo.data.model.q;
import com.duoduo.util.g;
import com.duoduo.util.w;
import com.pgl.sys.ces.out.ISdkLite;
import com.shoujiduoduo.dj.R;
import d.e.b.f.r;
import d.e.b.g.n;
import d.e.d.h1.c;
import d.e.d.o;
import java.util.List;

/* compiled from: SelLocalVideoFragment.java */
/* loaded from: classes.dex */
public class j extends c implements AdapterView.OnItemClickListener, View.OnClickListener {
    private static final String A0 = "SelLocalVideoFragment";
    private k v0;
    private GridView w0;
    private View x0;
    private TextView y0;
    private View z0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SelLocalVideoFragment.java */
    /* loaded from: classes.dex */
    public class a implements Runnable {
        a() {
        }

        /* renamed from: ًًًًٌُُِِِِّّّْْٖٖٜٕٕٟٕٟٜٜ٘ٗٔٛٙٛٝٔٚٔٝٔٝ٘  reason: not valid java name and contains not printable characters */
        private static String m3359(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 35357));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 8360));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 49150));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًٌََََََُُِِِِّّّْٟٖٟٕٜٖٖٞٛٔٛٞٚٓٞ٘ٞٛ٘ٙٛٙ  reason: not valid java name and contains not printable characters */
        private static int m3360(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-886444440);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        @Override // java.lang.Runnable
        public void run() {
            n.h().g();
        }
    }

    public static j a(q qVar) {
        j jVar = new j();
        Bundle bundle = new Bundle();
        bundle.putSerializable(m3357("忪큎蛕ﾊ忽큘蛐").intern(), qVar);
        jVar.m(bundle);
        return jVar;
    }

    private void z0() {
        w.a(w.b.NORMAL, new a());
    }

    /* renamed from: ٌٌٍٍَََُُُُُّْْٖٕٜٕٜٕٞٙٔٚٝٙٓٓٗ٘ٞٓٔٓٗٓٛٙٝ  reason: not valid java name and contains not printable characters */
    private static String m3357(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 24472));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 53291));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 34468));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًًٌٍَُُِْْْٟٜٜٖٜٕٕٙ٘ٔٝٓٙٓ٘ٚٛٚٛٔٚٔٗٗٛٝ٘ٞ  reason: not valid java name and contains not printable characters */
    private static int m3358(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-608755158);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    public final void c(Bundle bundle) {
        j.super.c(bundle);
        this.d0 = (q) g().getSerializable(m3357("忪큎蛕ﾊ忽큘蛐").intern());
        this.v0 = new k(b());
        this.v0.a(this);
    }

    public void f0() {
        j.super.f0();
        z0();
    }

    public void g0() {
        j.super.g0();
        i.b.a.c.e().e(this);
    }

    public void h0() {
        j.super.h0();
        i.b.a.c.e().g(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == R.id.list_song_select && view.getTag() != null) {
            d.e.b.a.CurSelUploadVideo = this.v0.getItem(((Integer) view.getTag()).intValue());
            o.s(b());
        }
    }

    @i.b.a.j(threadMode = i.b.a.o.MAIN)
    public void onEventPlayStateChanged(r rVar) {
        List<Video> list;
        if (rVar == null || (list = rVar.f7863a) == null || list.size() <= 0) {
            this.z0.setVisibility(8);
            View view = this.x0;
            if (view != null) {
                view.setVisibility(0);
                return;
            }
            return;
        }
        if (rVar.f7864b == 0) {
            this.v0.c(rVar.f7863a);
        } else {
            this.v0.b(rVar.f7863a);
        }
        this.z0.setVisibility(8);
        View view2 = this.x0;
        if (view2 != null) {
            view2.setVisibility(8);
        }
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> adapterView, View view, int i2, long j2) {
        Video item = this.v0.getItem(i2);
        if (item != null) {
            d.e.b.a.CurSelUploadVideo = item;
            o.z(b());
        }
    }

    public View a(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View inflate = layoutInflater.inflate(m3358(1428564570), viewGroup, false);
        this.z0 = inflate.findViewById(R.id.state_loading);
        this.z0.setVisibility(0);
        ((TextView) inflate.findViewById(R.id.loading_content)).setText(m3358(1428500017));
        this.w0 = (GridView) inflate.findViewById(R.id.data_view);
        this.w0.setAdapter((ListAdapter) this.v0);
        a(this.w0);
        this.w0.setOnItemClickListener(this);
        this.x0 = inflate.findViewById(R.id.state_no_content);
        this.y0 = (TextView) inflate.findViewById(R.id.tv_tips_nocontent);
        this.y0.setText(g.TIP_SEL_LOCAL_VIDEO_NONE);
        this.h0 = true;
        return inflate;
    }
}
