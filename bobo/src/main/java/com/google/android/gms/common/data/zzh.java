package com.google.android.gms.common.data;

import java.util.NoSuchElementException;

public final class zzh<T> extends zzb<T> {
    private T zzfwq;

    public zzh(DataBuffer<T> dataBuffer) {
        super(dataBuffer);
    }

    @Override // java.util.Iterator, com.google.android.gms.common.data.zzb
    public final T next() {
        if (hasNext()) {
            this.zzfvv++;
            if (this.zzfvv == 0) {
                this.zzfwq = (T) this.zzfvu.get(0);
                T t = this.zzfwq;
                if (!(t instanceof zzc)) {
                    String valueOf = String.valueOf(t.getClass());
                    StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 44);
                    sb.append("DataBuffer reference of type ");
                    sb.append(valueOf);
                    sb.append(" is not movable");
                    throw new IllegalStateException(sb.toString());
                }
            } else {
                this.zzfwq.zzbx(this.zzfvv);
            }
            return this.zzfwq;
        }
        int i = this.zzfvv;
        StringBuilder sb2 = new StringBuilder(46);
        sb2.append("Cannot advance the iterator beyond ");
        sb2.append(i);
        throw new NoSuchElementException(sb2.toString());
    }
}
