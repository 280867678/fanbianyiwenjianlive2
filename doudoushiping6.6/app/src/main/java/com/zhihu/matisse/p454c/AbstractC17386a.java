package com.zhihu.matisse.p454c;

import android.content.Context;
import com.zhihu.matisse.MimeType;
import com.zhihu.matisse.internal.entity.C17400b;
import com.zhihu.matisse.internal.entity.Item;
import java.util.Set;

/* renamed from: com.zhihu.matisse.c.a */
/* loaded from: classes5.dex */
public abstract class AbstractC17386a {

    /* renamed from: a */
    public static final int f55213a = 0;

    /* renamed from: b */
    public static final int f55214b = Integer.MAX_VALUE;

    /* renamed from: c */
    public static final int f55215c = 1024;

    /* renamed from: a */
    public abstract C17400b m18504a(Context context, Item item);

    /* renamed from: a */
    protected abstract Set<MimeType> m18505a();

    /* renamed from: b */
    protected boolean m18503b(Context context, Item item) {
        for (MimeType mimeType : m18505a()) {
            if (mimeType.checkType(context.getContentResolver(), item.m18429a())) {
                return true;
            }
        }
        return false;
    }
}
