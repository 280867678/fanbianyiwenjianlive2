package com.one.cucumber.adapter;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import com.one.cucumber.C8932e;
import com.one.cucumber.entity.GridItem;
import com.one.cucumber.p290i.C9025c;
import com.one.cucumber.p292ui.NavActivity;
import com.one.cucumber.p292ui.classify.ClassifyActivity;
import com.one.cucumber.p292ui.video.VideoPlayActivity;
import com.one.cucumber.utils.C10724x;
import com.one.cucumber.widget.component.VideoTagView;
import java.util.ArrayList;

/* renamed from: com.one.cucumber.adapter.e */
/* loaded from: classes4.dex */
public class C8775e extends ArrayAdapter implements AdapterView.OnItemClickListener {

    /* renamed from: a */
    public static final int f28530a = 1;

    /* renamed from: b */
    public static final int f28531b = 2;

    /* renamed from: c */
    public static final int f28532c = 1;

    /* renamed from: d */
    public static final int f28533d = 2;

    /* renamed from: e */
    public static final int f28534e = 3;

    /* renamed from: f */
    private int f28535f;

    /* renamed from: g */
    private String f28536g;

    /* renamed from: h */
    private boolean f28537h;

    /* renamed from: i */
    private boolean f28538i;

    /* renamed from: j */
    private Context f28539j;

    /* renamed from: k */
    private int f28540k;

    /* renamed from: l */
    private ArrayList<GridItem> f28541l;

    /* renamed from: m */
    private int f28542m;

    /* renamed from: n */
    private int f28543n;

    /* renamed from: o */
    private int f28544o;

    /* renamed from: p */
    private int f28545p;

    /* renamed from: q */
    private int f28546q;

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public long getItemId(int i) {
        return 0L;
    }

    /* renamed from: a */
    public int m41636a() {
        return this.f28546q;
    }

    /* renamed from: a */
    public void m41635a(int i) {
        this.f28546q = i;
    }

    /* renamed from: b */
    public void m41631b(int i) {
        this.f28543n = i;
    }

    /* renamed from: c */
    public void m41630c(int i) {
        this.f28544o = i;
    }

    public C8775e(Context context, int i, ArrayList<GridItem> arrayList, int i2, int i3, int i4, int i5) {
        super(context, i, arrayList);
        this.f28537h = true;
        this.f28541l = new ArrayList<>();
        this.f28546q = 0;
        this.f28539j = context;
        this.f28540k = i;
        this.f28541l = arrayList;
        this.f28542m = i2;
        this.f28543n = i3;
        this.f28544o = i4;
        this.f28545p = i5;
    }

    public C8775e(Context context, int i, ArrayList<GridItem> arrayList, int i2, int i3, int i4, int i5, boolean z) {
        super(context, i, arrayList);
        this.f28537h = true;
        this.f28541l = new ArrayList<>();
        this.f28546q = 0;
        this.f28539j = context;
        this.f28540k = i;
        this.f28541l = arrayList;
        this.f28542m = i2;
        this.f28543n = i3;
        this.f28544o = i4;
        this.f28545p = i5;
        this.f28537h = z;
    }

    public C8775e(Context context, int i, ArrayList<GridItem> arrayList, int i2, int i3, int i4, int i5, boolean z, String str, int i6) {
        super(context, i, arrayList);
        this.f28537h = true;
        this.f28541l = new ArrayList<>();
        this.f28546q = 0;
        this.f28539j = context;
        this.f28540k = i;
        this.f28541l = arrayList;
        this.f28542m = i2;
        this.f28543n = i3;
        this.f28544o = i4;
        this.f28545p = i5;
        this.f28537h = z;
        this.f28535f = i6;
        this.f28536g = str;
    }

    public C8775e(Context context, int i, ArrayList<GridItem> arrayList, int i2, int i3, int i4, int i5, boolean z, String str, int i6, boolean z2) {
        super(context, i, arrayList);
        this.f28537h = true;
        this.f28541l = new ArrayList<>();
        this.f28546q = 0;
        this.f28539j = context;
        this.f28540k = i;
        this.f28541l = arrayList;
        this.f28542m = i2;
        this.f28543n = i3;
        this.f28544o = i4;
        this.f28545p = i5;
        this.f28537h = z;
        this.f28538i = z2;
        this.f28535f = i6;
        this.f28536g = str;
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public int getCount() {
        ArrayList<GridItem> arrayList = this.f28541l;
        if (arrayList != null) {
            return arrayList.size();
        }
        return 0;
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public Object getItem(int i) {
        if (i < 0 || i >= getCount()) {
            return null;
        }
        return this.f28541l.get(i);
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x0125, code lost:
        if (r0 != 2) goto L43;
     */
    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.view.View getView(int r6, android.view.View r7, android.view.ViewGroup r8) {
        /*
            Method dump skipped, instructions count: 364
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.one.cucumber.adapter.C8775e.getView(int, android.view.View, android.view.ViewGroup):android.view.View");
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
        GridItem gridItem = this.f28541l.get(i);
        int i2 = this.f28545p;
        if (i2 == 1) {
            int i3 = this.f28535f;
            if (i3 == 1) {
                C8932e.m41311a("首页", C9025c.C9089w.C9098i.f30055d, this.f28536g, gridItem.getMovid() + C10724x.m35987d(gridItem.getTitle()));
            } else if (i3 == 2) {
                C8932e.m41311a("发现", C9025c.C9058c.C9062d.f29908b, this.f28536g, gridItem.getMovid() + C10724x.m35987d(gridItem.getTitle()));
            }
            VideoPlayActivity.m37181a(this.f28539j, gridItem.getMovid(), gridItem.getTitle(), gridItem.getAddress());
        } else if (i2 != 2) {
            if (i2 == 3) {
                ClassifyActivity.m40173a(this.f28539j, gridItem);
            }
        } else if (gridItem.getNavCls() == 3) {
            m41634a(gridItem.getNavLink());
        } else {
            if (this.f28535f == 2) {
                C8932e.m41311a("发现", this.f28536g, gridItem.getTitle());
            }
            if (gridItem.getNavCls() == 2) {
                NavActivity.m40360a(this.f28539j, gridItem.getNavid(), gridItem.getClassId(), gridItem.getNavCls(), gridItem.getTitle(), 2);
            } else {
                NavActivity.m40358a(this.f28539j, gridItem.getNavid(), gridItem.getNavCls(), gridItem.getTitle(), 2);
            }
        }
    }

    /* renamed from: com.one.cucumber.adapter.e$a */
    /* loaded from: classes4.dex */
    private class C8777a {

        /* renamed from: a */
        TextView f28547a;

        /* renamed from: b */
        ImageView f28548b;

        /* renamed from: c */
        TextView f28549c;

        /* renamed from: d */
        TextView f28550d;

        /* renamed from: e */
        ImageView f28551e;

        /* renamed from: f */
        ImageView f28552f;

        /* renamed from: g */
        VideoTagView f28553g;

        private C8777a() {
        }
    }

    /* renamed from: b */
    public ArrayList<GridItem> m41632b() {
        return m41632b();
    }

    /* renamed from: a */
    public void m41633a(ArrayList<GridItem> arrayList) {
        this.f28541l = arrayList;
    }

    /* renamed from: a */
    public void m41634a(String str) {
        try {
            Intent intent = new Intent();
            intent.setAction("android.intent.action.VIEW");
            intent.setData(Uri.parse(str));
            this.f28539j.startActivity(intent);
        } catch (ActivityNotFoundException e) {
            e.getMessage();
        }
    }
}
