package com.previewlibrary;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import android.support.annotation.AbstractC0208af;
import android.support.p019v4.app.Fragment;
import com.previewlibrary.enitity.IThumbViewInfo;
import com.previewlibrary.p313a.AbstractC11289c;
import com.previewlibrary.view.BasePhotoFragment;
import com.umeng.socialize.net.dplus.C16398a;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes4.dex */
public final class GPreviewBuilder {

    /* renamed from: a */
    private Activity f38596a;

    /* renamed from: b */
    private Intent f38597b = new Intent();

    /* renamed from: c */
    private Class f38598c;

    /* renamed from: d */
    private AbstractC11289c f38599d;

    /* loaded from: classes4.dex */
    public enum IndicatorType {
        Dot,
        Number
    }

    private GPreviewBuilder(@AbstractC0208af Activity activity) {
        this.f38596a = activity;
    }

    /* renamed from: a */
    public static GPreviewBuilder m34026a(@AbstractC0208af Activity activity) {
        return new GPreviewBuilder(activity);
    }

    /* renamed from: a */
    public static GPreviewBuilder m34025a(@AbstractC0208af Fragment fragment) {
        return new GPreviewBuilder(fragment.getActivity());
    }

    /* renamed from: a */
    public GPreviewBuilder m34021a(@AbstractC0208af Class cls) {
        this.f38598c = cls;
        this.f38597b.setClass(this.f38596a, cls);
        return this;
    }

    /* renamed from: a */
    public GPreviewBuilder m34020a(@AbstractC0208af Class cls, @AbstractC0208af Bundle bundle) {
        this.f38598c = cls;
        this.f38597b.setClass(this.f38596a, cls);
        this.f38597b.putExtras(bundle);
        return this;
    }

    /* renamed from: a */
    public <T extends IThumbViewInfo> GPreviewBuilder m34019a(@AbstractC0208af List<T> list) {
        this.f38597b.putParcelableArrayListExtra("imagePaths", new ArrayList<>(list));
        return this;
    }

    /* renamed from: a */
    public <E extends IThumbViewInfo> GPreviewBuilder m34022a(@AbstractC0208af E e) {
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
        arrayList.add(e);
        this.f38597b.putParcelableArrayListExtra("imagePaths", arrayList);
        return this;
    }

    /* renamed from: b */
    public GPreviewBuilder m34015b(@AbstractC0208af Class<? extends BasePhotoFragment> cls) {
        this.f38597b.putExtra("className", cls);
        return this;
    }

    /* renamed from: a */
    public GPreviewBuilder m34027a(int i) {
        this.f38597b.putExtra(C16398a.f51281O, i);
        return this;
    }

    /* renamed from: a */
    public GPreviewBuilder m34024a(@AbstractC0208af IndicatorType indicatorType) {
        this.f38597b.putExtra("type", indicatorType);
        return this;
    }

    /* renamed from: a */
    public GPreviewBuilder m34018a(boolean z) {
        this.f38597b.putExtra("isDrag", z);
        return this;
    }

    /* renamed from: a */
    public GPreviewBuilder m34017a(boolean z, float f) {
        this.f38597b.putExtra("isDrag", z);
        this.f38597b.putExtra("sensitivity", f);
        return this;
    }

    /* renamed from: b */
    public GPreviewBuilder m34014b(boolean z) {
        this.f38597b.putExtra("isShow", z);
        return this;
    }

    /* renamed from: c */
    public GPreviewBuilder m34013c(boolean z) {
        this.f38597b.putExtra("isSingleFling", z);
        return this;
    }

    /* renamed from: b */
    public GPreviewBuilder m34016b(int i) {
        this.f38597b.putExtra("duration", i);
        return this;
    }

    /* renamed from: d */
    public GPreviewBuilder m34012d(boolean z) {
        this.f38597b.putExtra("isFullscreen", z);
        return this;
    }

    /* renamed from: e */
    public GPreviewBuilder m34011e(boolean z) {
        this.f38597b.putExtra("isScale", z);
        return this;
    }

    /* renamed from: a */
    public GPreviewBuilder m34023a(AbstractC11289c cVar) {
        this.f38599d = cVar;
        return this;
    }

    /* renamed from: a */
    public void m34028a() {
        Class<?> cls = this.f38598c;
        if (cls == null) {
            this.f38597b.setClass(this.f38596a, GPreviewActivity.class);
        } else {
            this.f38597b.setClass(this.f38596a, cls);
        }
        BasePhotoFragment.f38612f = this.f38599d;
        this.f38596a.startActivity(this.f38597b);
        this.f38596a.overridePendingTransition(0, 0);
        this.f38597b = null;
        this.f38596a = null;
    }
}
