package com.basics.frame.bean;

import com.bumptech.glide.load.p279p.C3675g;
import p423f.p437x.p439c.C7229g;

/* loaded from: classes.dex */
public final class ImageModel extends C3675g {
    private final String url;

    public ImageModel() {
        this(null, 1, null);
    }

    public ImageModel(String str) {
        super(str);
        this.url = str;
    }

    public /* synthetic */ ImageModel(String str, int i, C7229g c7229g) {
        this((i & 1) != 0 ? "" : str);
    }

    public final String getUrl() {
        return this.url;
    }
}
