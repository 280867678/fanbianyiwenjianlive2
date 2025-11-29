package defpackage;

import com.google.android.exoplayer2.offline.b;
import java.util.Collections;
import java.util.List;

/* compiled from: HlsPlaylist.java */
/* renamed from: re  reason: default package */
/* loaded from: classes.dex */
public abstract class re implements b<re, Object> {
    public final String a;

    /* JADX INFO: Access modifiers changed from: protected */
    public re(String str, List<String> list) {
        this.a = str;
        Collections.unmodifiableList(list);
    }
}
