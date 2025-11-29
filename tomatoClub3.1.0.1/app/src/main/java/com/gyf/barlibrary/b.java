package com.gyf.barlibrary;

import android.database.ContentObserver;
import android.support.annotation.ColorInt;
import android.support.annotation.FloatRange;
import android.support.v4.view.ViewCompat;
import android.view.View;
import java.util.HashMap;
import java.util.Map;

/* compiled from: BarParams.java */
/* loaded from: classes.dex */
public class b implements Cloneable {
    public ContentObserver A;
    public View o;
    public View p;

    /* renamed from: q  reason: collision with root package name */
    public View f77q;
    @ColorInt
    public int r;
    public e y;
    public g z;
    @ColorInt
    public int a = 0;
    @ColorInt
    public int b = ViewCompat.MEASURED_STATE_MASK;
    @FloatRange(from = 0.0d, to = 1.0d)
    public float c = 0.0f;
    @FloatRange(from = 0.0d, to = 1.0d)
    float d = 0.0f;
    public boolean e = false;
    public boolean f = this.e;
    public BarHide g = BarHide.FLAG_SHOW_BAR;
    public boolean h = false;
    public boolean i = true;
    @ColorInt
    public int j = ViewCompat.MEASURED_STATE_MASK;
    @ColorInt
    public int k = ViewCompat.MEASURED_STATE_MASK;
    public Map<View, Map<Integer, Integer>> l = new HashMap();
    @FloatRange(from = 0.0d, to = 1.0d)
    public float m = 0.0f;
    public boolean n = false;
    public boolean s = false;
    public boolean t = false;
    public int u = 18;
    public boolean v = true;
    public boolean w = true;
    public boolean x = false;

    /* JADX INFO: Access modifiers changed from: protected */
    public b clone() {
        try {
            return (b) super.clone();
        } catch (CloneNotSupportedException e) {
            e.printStackTrace();
            return null;
        }
    }
}
