package com.yanzhenjie.recyclerview;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.support.annotation.AbstractC0220ap;
import android.support.annotation.AbstractC0221aq;
import android.support.annotation.AbstractC0237k;
import android.support.annotation.AbstractC0239m;
import android.support.annotation.AbstractC0242p;
import android.support.p019v4.content.ContextCompat;

/* renamed from: com.yanzhenjie.recyclerview.m */
/* loaded from: classes5.dex */
public class C17297m {

    /* renamed from: a */
    private Context f54966a;

    /* renamed from: b */
    private Drawable f54967b;

    /* renamed from: c */
    private Drawable f54968c;

    /* renamed from: d */
    private String f54969d;

    /* renamed from: e */
    private ColorStateList f54970e;

    /* renamed from: f */
    private int f54971f;

    /* renamed from: g */
    private Typeface f54972g;

    /* renamed from: h */
    private int f54973h;

    /* renamed from: i */
    private int f54974i = -2;

    /* renamed from: j */
    private int f54975j = -2;

    /* renamed from: k */
    private int f54976k = 0;

    public C17297m(Context context) {
        this.f54966a = context;
    }

    /* renamed from: a */
    public C17297m m18909a(@AbstractC0242p int i) {
        return m18907a(ContextCompat.getDrawable(this.f54966a, i));
    }

    /* renamed from: a */
    public C17297m m18907a(Drawable drawable) {
        this.f54967b = drawable;
        return this;
    }

    /* renamed from: b */
    public C17297m m18904b(@AbstractC0239m int i) {
        return m18901c(ContextCompat.getColor(this.f54966a, i));
    }

    /* renamed from: c */
    public C17297m m18901c(@AbstractC0237k int i) {
        this.f54967b = new ColorDrawable(i);
        return this;
    }

    /* renamed from: a */
    public Drawable m18910a() {
        return this.f54967b;
    }

    /* renamed from: d */
    public C17297m m18899d(@AbstractC0242p int i) {
        return m18903b(ContextCompat.getDrawable(this.f54966a, i));
    }

    /* renamed from: b */
    public C17297m m18903b(Drawable drawable) {
        this.f54968c = drawable;
        return this;
    }

    /* renamed from: b */
    public Drawable m18905b() {
        return this.f54968c;
    }

    /* renamed from: e */
    public C17297m m18897e(@AbstractC0220ap int i) {
        return m18906a(this.f54966a.getString(i));
    }

    /* renamed from: a */
    public C17297m m18906a(String str) {
        this.f54969d = str;
        return this;
    }

    /* renamed from: c */
    public String m18902c() {
        return this.f54969d;
    }

    /* renamed from: f */
    public C17297m m18895f(@AbstractC0239m int i) {
        return m18893g(ContextCompat.getColor(this.f54966a, i));
    }

    /* renamed from: g */
    public C17297m m18893g(@AbstractC0237k int i) {
        this.f54970e = ColorStateList.valueOf(i);
        return this;
    }

    /* renamed from: d */
    public ColorStateList m18900d() {
        return this.f54970e;
    }

    /* renamed from: h */
    public C17297m m18891h(int i) {
        this.f54971f = i;
        return this;
    }

    /* renamed from: e */
    public int m18898e() {
        return this.f54971f;
    }

    /* renamed from: i */
    public C17297m m18889i(@AbstractC0221aq int i) {
        this.f54973h = i;
        return this;
    }

    /* renamed from: f */
    public int m18896f() {
        return this.f54973h;
    }

    /* renamed from: a */
    public C17297m m18908a(Typeface typeface) {
        this.f54972g = typeface;
        return this;
    }

    /* renamed from: g */
    public Typeface m18894g() {
        return this.f54972g;
    }

    /* renamed from: j */
    public C17297m m18887j(int i) {
        this.f54974i = i;
        return this;
    }

    /* renamed from: h */
    public int m18892h() {
        return this.f54974i;
    }

    /* renamed from: k */
    public C17297m m18886k(int i) {
        this.f54975j = i;
        return this;
    }

    /* renamed from: i */
    public int m18890i() {
        return this.f54975j;
    }

    /* renamed from: l */
    public C17297m m18885l(int i) {
        this.f54976k = i;
        return this;
    }

    /* renamed from: j */
    public int m18888j() {
        return this.f54976k;
    }
}
