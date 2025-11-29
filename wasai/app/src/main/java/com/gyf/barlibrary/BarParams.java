package com.gyf.barlibrary;

import android.database.ContentObserver;
import android.view.View;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.gyf.barlibrary.c */
/* loaded from: classes.dex */
public class BarParams implements Cloneable {

    /* renamed from: E */
    public KeyboardPatch f15087E;

    /* renamed from: F */
    public OnKeyboardListener f15088F;

    /* renamed from: G */
    public ContentObserver f15089G;

    /* renamed from: s */
    public View f15108s;

    /* renamed from: t */
    public View f15109t;

    /* renamed from: u */
    public View f15110u;

    /* renamed from: v */
    public int f15111v;

    /* renamed from: a */
    public int f15090a = 0;

    /* renamed from: b */
    public int f15091b = -16777216;

    /* renamed from: c */
    public float f15092c = 0.0f;

    /* renamed from: d */
    float f15093d = 0.0f;

    /* renamed from: e */
    public boolean f15094e = false;

    /* renamed from: f */
    public boolean f15095f = this.f15094e;

    /* renamed from: g */
    public BarHide f15096g = BarHide.FLAG_SHOW_BAR;

    /* renamed from: h */
    public boolean f15097h = false;

    /* renamed from: i */
    public boolean f15098i = true;

    /* renamed from: j */
    public int f15099j = -16777216;

    /* renamed from: k */
    public int f15100k = -16777216;

    /* renamed from: l */
    public Map<View, Map<Integer, Integer>> f15101l = new HashMap();

    /* renamed from: m */
    public float f15102m = 0.0f;

    /* renamed from: n */
    public boolean f15103n = false;

    /* renamed from: o */
    public int f15104o = 0;

    /* renamed from: p */
    public int f15105p = -16777216;

    /* renamed from: q */
    public float f15106q = 0.0f;

    /* renamed from: r */
    public int f15107r = this.f15091b;

    /* renamed from: w */
    public boolean f15112w = false;

    /* renamed from: x */
    public boolean f15113x = false;

    /* renamed from: y */
    public boolean f15114y = false;

    /* renamed from: z */
    public int f15115z = 18;

    /* renamed from: A */
    public boolean f15083A = true;

    /* renamed from: B */
    public boolean f15084B = true;
    @Deprecated

    /* renamed from: C */
    public boolean f15085C = false;

    /* renamed from: D */
    public boolean f15086D = false;

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public BarParams clone() {
        try {
            return (BarParams) super.clone();
        } catch (CloneNotSupportedException e) {
            e.printStackTrace();
            return null;
        }
    }
}
