package com.ogaclejapan.smarttablayout.utils;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.LayoutRes;

/* loaded from: classes8.dex */
public class ViewPagerItem extends PagerItem {
    private final int resource;

    protected ViewPagerItem(CharSequence charSequence, float f, @LayoutRes int i) {
        super(charSequence, f);
        this.resource = i;
    }

    /* renamed from: of */
    public static ViewPagerItem m1310of(CharSequence charSequence, @LayoutRes int i) {
        return m1311of(charSequence, 1.0f, i);
    }

    /* renamed from: of */
    public static ViewPagerItem m1311of(CharSequence charSequence, float f, @LayoutRes int i) {
        return new ViewPagerItem(charSequence, f, i);
    }

    public View initiate(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        return layoutInflater.inflate(this.resource, viewGroup, false);
    }
}
