package com.airbnb.lottie.model.content;

import android.support.annotation.AbstractC0209ag;
import android.util.Log;
import com.airbnb.lottie.C2522e;
import com.airbnb.lottie.C2537g;
import com.airbnb.lottie.model.layer.AbstractC2594a;
import com.airbnb.lottie.p048a.p049a.AbstractC2431b;
import com.airbnb.lottie.p048a.p049a.C2440k;

/* loaded from: classes2.dex */
public class MergePaths implements AbstractC2579b {

    /* renamed from: a */
    private final String f4963a;

    /* renamed from: b */
    private final MergePathsMode f4964b;

    /* loaded from: classes2.dex */
    public enum MergePathsMode {
        Merge,
        Add,
        Subtract,
        Intersect,
        ExcludeIntersections;

        public static MergePathsMode forId(int i) {
            if (i == 1) {
                return Merge;
            }
            if (i == 2) {
                return Add;
            }
            if (i == 3) {
                return Subtract;
            }
            if (i == 4) {
                return Intersect;
            }
            if (i != 5) {
                return Merge;
            }
            return ExcludeIntersections;
        }
    }

    public MergePaths(String str, MergePathsMode mergePathsMode) {
        this.f4963a = str;
        this.f4964b = mergePathsMode;
    }

    /* renamed from: a */
    public String m67350a() {
        return this.f4963a;
    }

    /* renamed from: b */
    public MergePathsMode m67349b() {
        return this.f4964b;
    }

    @Override // com.airbnb.lottie.model.content.AbstractC2579b
    @AbstractC0209ag
    /* renamed from: a */
    public AbstractC2431b mo67278a(C2537g gVar, AbstractC2594a aVar) {
        if (gVar.m67428c()) {
            return new C2440k(this);
        }
        Log.w(C2522e.f4797a, "Animation contains merge paths but they are disabled.");
        return null;
    }

    public String toString() {
        return "MergePaths{mode=" + this.f4964b + '}';
    }
}
