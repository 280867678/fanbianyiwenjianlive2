package com.basics.frame.bean;

import com.bumptech.glide.load.p278p.C3693g;
import p421f.p435x.p437c.C7256g;

/* loaded from: classes.dex */
public final class ImageModel extends C3693g {
    private final String url;

    public ImageModel() {
        this(null, 1, null);
    }

    public ImageModel(String str) {
        super(str);
        this.url = str;
    }

    public /* synthetic */ ImageModel(String str, int i, C7256g c7256g) {
        this((i & 1) != 0 ? "" : str);
    }

    public final String getUrl() {
        return this.url;
    }
}
