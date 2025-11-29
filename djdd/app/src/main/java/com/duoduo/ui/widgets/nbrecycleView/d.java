package com.duoduo.ui.widgets.nbrecycleView;

import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.view.View;
import com.duoduo.ui.widgets.nbrecycleView.a;
import com.duoduo.util.h;
import com.pgl.sys.ces.out.ISdkLite;
import com.shoujiduoduo.dj.R;
import java.util.List;

/* compiled from: ScrollSubFragment.java */
/* loaded from: classes.dex */
public class d extends d.e.d.h1.a implements com.duoduo.ui.widgets.nbrecycleView.a {
    private List<Object> f1;
    protected NBRecycleView g1;
    protected b h1;
    private a.AbstractC0108a i1;
    protected int c1 = 0;
    protected int d1 = 0;
    private boolean e1 = true;
    protected int j1 = 0;

    /* compiled from: ScrollSubFragment.java */
    /* loaded from: classes.dex */
    class a extends RecyclerView.s {
        a() {
        }

        /* renamed from: ًٌٍَُُِِِّّْْْٕٟٕٖٖٕٟٕٟٜٖٕٗٚٝٔٓٙٝٝٝٞٝٚٙٝ  reason: not valid java name and contains not printable characters */
        private static int m3839(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 747578519;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ٌٍٍٍٍٍٍِْْْٕٖٖٕٖٖٕٙ٘ٞٔٙٚٞ٘ٝٙٔٚٛٔٓٔٛٙٓٙٚٚ  reason: not valid java name and contains not printable characters */
        private static String m3840(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 41601));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 13380));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 19932));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        public void a(RecyclerView recyclerView, int i2, int i3) {
            d.super.a(recyclerView, i2, i3);
            if (d.this.e1 && i3 == 0) {
                d.this.e1 = false;
            } else if (d.this.W() || d.this.i1 != null) {
                a.AbstractC0108a aVar = d.this.i1;
                d dVar = d.this;
                aVar.a(dVar, 0, dVar.g1.getViewScrollY(), i2, i3);
            }
        }
    }

    /* renamed from: ًًًٌٌٌٌٍَُّْْٕٟٜٕٟٖٜٜٖٟٝٛٗٗٗ٘ٚٚٚ٘ٞٞٝٝٓ٘ٙ  reason: not valid java name and contains not printable characters */
    private static int m3837(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1220041222;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًٌٌٌٌٌٍَََََُُُِِِِْٜٖٕٕٖٕٕٕٔٚٓٓٝٓٛٓٞٗٗ٘  reason: not valid java name and contains not printable characters */
    private static String m3838(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 38456));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 8711));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 62654));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    @Override // d.e.d.h1.m
    protected boolean E0() {
        return true;
    }

    protected b b(int i2, int i3) {
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // d.e.d.h1.a, d.e.d.h1.m
    public void d(View view) {
        this.g1 = (NBRecycleView) view.findViewById(R.id.content_lv);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(b());
        linearLayoutManager.b(false);
        this.g1.setLayoutManager(linearLayoutManager);
        this.h1 = b(this.c1, this.d1);
        this.h1.f();
        this.g1.setAdapter(this.h1);
        this.g1.setListener(new a());
        this.g1.setScrollOverHeight((h.WIDTH * 150) / 1080);
    }

    @Override // d.e.d.h1.a
    protected void e(View view) {
        this.h1.a(view);
    }

    @Override // com.duoduo.ui.widgets.nbrecycleView.a
    public void b(int i2) {
        NBRecycleView nBRecycleView;
        if (this.e1 && (nBRecycleView = this.g1) != null) {
            nBRecycleView.scrollBy(0, i2);
        }
    }

    @Override // com.duoduo.ui.widgets.nbrecycleView.a
    public void a(a.AbstractC0108a aVar) {
        this.i1 = aVar;
    }

    @Override // com.duoduo.ui.widgets.nbrecycleView.a
    public void a(int i2) {
        List<Object> list;
        NBRecycleView nBRecycleView = this.g1;
        if ((nBRecycleView == null || nBRecycleView.getViewScrollY() == 0) && ((list = this.f1) == null || list.isEmpty())) {
            this.j1 = i2;
            return;
        }
        NBRecycleView nBRecycleView2 = this.g1;
        if (nBRecycleView2 == null) {
            return;
        }
        if (nBRecycleView2.getViewScrollY() >= i2) {
            this.g1.scrollBy(0, (this.g1.getViewScrollY() - i2) * (-1));
        } else {
            this.g1.scrollBy(0, i2);
        }
    }
}
