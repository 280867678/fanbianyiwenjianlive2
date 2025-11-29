package com.one.tomato.adapter;

import android.content.Context;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.one.fq.ad.R;

/* compiled from: ViewHolder.java */
/* loaded from: classes.dex */
public class g {
    private final SparseArray<View> a = new SparseArray<>();
    private View b;

    private g(Context context, ViewGroup viewGroup, int i, int i2) {
        this.b = LayoutInflater.from(context).inflate(i, viewGroup, false);
        this.b.setTag(R.string.app_name, this);
    }

    public static g a(Context context, View view, ViewGroup viewGroup, int i, int i2) {
        if (view == null) {
            return new g(context, viewGroup, i, i2);
        }
        return (g) view.getTag(R.string.app_name);
    }

    public View a() {
        return this.b;
    }

    public <T extends View> T a(int i) {
        T t = (T) this.a.get(i);
        if (t != null) {
            return t;
        }
        T t2 = (T) this.b.findViewById(i);
        this.a.put(i, t2);
        return t2;
    }

    public g a(int i, String str) {
        if (TextUtils.isEmpty(str)) {
            str = "";
        }
        ((TextView) a(i)).setText(str);
        return this;
    }
}
