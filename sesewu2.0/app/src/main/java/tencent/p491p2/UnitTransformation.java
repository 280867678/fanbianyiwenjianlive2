package tencent.p491p2;

import android.content.Context;
import java.security.MessageDigest;
import tencent.p212g2.Transformation;
import tencent.p305j2.Resource;

/* renamed from: tencent.p2.b */
/* loaded from: classes.dex */
public final class UnitTransformation<T> implements Transformation<T> {

    /* renamed from: b */
    public static final Transformation<?> f16883b = new UnitTransformation();

    @Override // tencent.p212g2.Transformation
    /* renamed from: a */
    public Resource<T> mo3142a(Context context, Resource<T> wVar, int i, int i2) {
        return wVar;
    }

    @Override // tencent.p212g2.Key
    /* renamed from: b */
    public void mo3141b(MessageDigest messageDigest) {
    }
}
