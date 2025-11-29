package com.airbnb.lottie.model.content;

import com.airbnb.lottie.f;
import com.airbnb.lottie.model.layer.a;
import java.util.Arrays;
import java.util.List;

/* compiled from: ShapeGroup.java */
/* loaded from: classes.dex */
public class j implements b {
    private final String a;
    private final List<b> b;

    public j(String str, List<b> list) {
        this.a = str;
        this.b = list;
    }

    public List<b> a() {
        return this.b;
    }

    public String b() {
        return this.a;
    }

    public String toString() {
        return "ShapeGroup{name='" + this.a + "' Shapes: " + Arrays.toString(this.b.toArray()) + '}';
    }

    @Override // com.airbnb.lottie.model.content.b
    public i a(f fVar, a aVar) {
        return new defpackage.j(fVar, aVar, this);
    }
}
