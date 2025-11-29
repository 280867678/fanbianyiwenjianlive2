package kotlin.text;

import java.util.regex.MatchResult;
import kotlin.collections.AbstractList;
import org.jetbrains.annotations.NotNull;

/* compiled from: Regex.kt */
/* loaded from: classes.dex */
public final class MatcherMatchResult$groupValues$1 extends AbstractList<String> {
    public final /* synthetic */ MatcherMatchResult this$0;

    /* renamed from: a */
    public /* bridge */ boolean m3730a(String str) {
        return super.contains(str);
    }

    /* renamed from: b */
    public /* bridge */ int m3729b(String str) {
        return super.indexOf(str);
    }

    /* renamed from: c */
    public /* bridge */ int m3728c(String str) {
        return super.lastIndexOf(str);
    }

    @Override // kotlin.collections.AbstractCollection, java.util.Collection
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof String) {
            return m3730a((String) obj);
        }
        return false;
    }

    @Override // kotlin.collections.AbstractList, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj instanceof String) {
            return m3729b((String) obj);
        }
        return -1;
    }

    @Override // kotlin.collections.AbstractList, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj instanceof String) {
            return m3728c((String) obj);
        }
        return -1;
    }

    @Override // kotlin.collections.AbstractCollection
    /* renamed from: a */
    public int mo3727a() {
        MatchResult a;
        a = this.this$0.m3732a();
        return a.groupCount() + 1;
    }

    @Override // kotlin.collections.AbstractList, java.util.List
    @NotNull
    public String get(int i) {
        MatchResult a;
        a = this.this$0.m3732a();
        String group = a.group(i);
        return group != null ? group : "";
    }
}
