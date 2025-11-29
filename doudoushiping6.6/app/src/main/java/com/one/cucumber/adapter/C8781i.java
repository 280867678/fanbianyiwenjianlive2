package com.one.cucumber.adapter;

import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.one.cucumber.C8607R;
import com.one.cucumber.p280d.C8930b;

/* renamed from: com.one.cucumber.adapter.i */
/* loaded from: classes4.dex */
public class C8781i {

    /* renamed from: a */
    private final SparseArray<View> f28563a = new SparseArray<>();

    /* renamed from: b */
    private int f28564b;

    /* renamed from: c */
    private View f28565c;

    /* renamed from: d */
    private Context f28566d;

    private C8781i(Context context, ViewGroup viewGroup, int i, int i2) {
        this.f28566d = context;
        this.f28564b = i2;
        this.f28565c = LayoutInflater.from(context).inflate(i, viewGroup, false);
        this.f28565c.setTag(C8607R.string.app_name, this);
    }

    /* renamed from: a */
    public static C8781i m41621a(Context context, View view, ViewGroup viewGroup, int i, int i2) {
        if (view == null) {
            return new C8781i(context, viewGroup, i, i2);
        }
        return (C8781i) view.getTag(C8607R.string.app_name);
    }

    /* renamed from: a */
    public View m41626a() {
        return this.f28565c;
    }

    /* renamed from: a */
    public <T extends View> T m41625a(int i) {
        T t = (T) this.f28563a.get(i);
        if (t != null) {
            return t;
        }
        T t2 = (T) this.f28565c.findViewById(i);
        this.f28563a.put(i, t2);
        return t2;
    }

    /* renamed from: a */
    public C8781i m41622a(int i, String str) {
        if (TextUtils.isEmpty(str)) {
            str = "";
        }
        ((TextView) m41625a(i)).setText(str);
        return this;
    }

    /* renamed from: a */
    public C8781i m41624a(int i, int i2) {
        ((ImageView) m41625a(i)).setImageResource(i2);
        return this;
    }

    /* renamed from: a */
    public C8781i m41623a(int i, Bitmap bitmap) {
        ((ImageView) m41625a(i)).setImageBitmap(bitmap);
        return this;
    }

    /* renamed from: b */
    public C8781i m41619b(int i, String str) {
        C8930b.m41336b((ImageView) m41625a(i), str);
        return this;
    }

    /* renamed from: b */
    public int m41620b() {
        return this.f28564b;
    }
}
