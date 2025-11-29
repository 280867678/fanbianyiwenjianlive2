package com.basics.frame.bean;

import com.bumptech.glide.load.p283p.C3766g;
import p426f.p440x.p442c.C7598g;

/* loaded from: classes.dex */
public final class ImageModel extends C3766g {
    private final String url;

    public ImageModel() {
        this(null, 1, null);
    }

    public ImageModel(String str) {
        super(str);
        this.url = str;
    }

    public /* synthetic */ ImageModel(String str, int i, C7598g c7598g) {
        this((i & 1) != 0 ? "" : str);
    }

    public final String getUrl() {
        return this.url;
    }
}
