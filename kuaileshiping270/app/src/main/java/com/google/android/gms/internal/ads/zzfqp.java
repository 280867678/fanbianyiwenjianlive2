package com.google.android.gms.internal.ads;

import com.google.android.exoplayer2.audio.Sonic;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes6.dex */
public final class zzfqp {
    public final zzfps zza;
    public final zzfqo zzb;

    public zzfqp(zzfqo zzfqoVar) {
        zzfpr zzfprVar = zzfpr.zza;
        this.zzb = zzfqoVar;
        this.zza = zzfprVar;
    }

    public static zzfqp zzb(int i) {
        return new zzfqp(new zzfql(Sonic.AMDF_FREQUENCY));
    }

    public static zzfqp zzc(zzfps zzfpsVar) {
        return new zzfqp(new zzfqj(zzfpsVar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Iterator<String> zzg(CharSequence charSequence) {
        return this.zzb.zza(this, charSequence);
    }

    public final Iterable<String> zzd(CharSequence charSequence) {
        if (charSequence != null) {
            return new zzfqm(this, charSequence);
        }
        throw null;
    }

    public final List<String> zzf(CharSequence charSequence) {
        Iterator<String> zzg = zzg(charSequence);
        ArrayList arrayList = new ArrayList();
        while (zzg.hasNext()) {
            arrayList.add(zzg.next());
        }
        return Collections.unmodifiableList(arrayList);
    }
}
