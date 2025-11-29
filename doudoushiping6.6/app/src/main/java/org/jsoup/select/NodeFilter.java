package org.jsoup.select;

import org.jsoup.nodes.AbstractC21239j;

/* loaded from: classes.dex */
public interface NodeFilter {

    /* loaded from: classes.dex */
    public enum FilterResult {
        CONTINUE,
        SKIP_CHILDREN,
        SKIP_ENTIRELY,
        REMOVE,
        STOP
    }

    /* renamed from: a */
    FilterResult mo1686a(AbstractC21239j jVar, int i);

    /* renamed from: b */
    FilterResult mo1684b(AbstractC21239j jVar, int i);
}
