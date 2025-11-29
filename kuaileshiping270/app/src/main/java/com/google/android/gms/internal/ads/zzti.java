package com.google.android.gms.internal.ads;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.os.Bundle;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifestParser;
import com.google.android.exoplayer2.upstream.DefaultDataSource;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.channels.FileChannel;

/* loaded from: classes6.dex */
public final class zzti extends zzdf {
    public final ContentResolver zza;
    @Nullable
    public Uri zzb;
    @Nullable
    public AssetFileDescriptor zzc;
    @Nullable
    public FileInputStream zzd;
    public long zze;
    public boolean zzf;

    public zzti(Context context) {
        super(false);
        this.zza = context.getContentResolver();
    }

    @Override // com.google.android.gms.internal.ads.zzdg
    public final int zzg(byte[] bArr, int i, int i2) throws zzth {
        if (i2 == 0) {
            return 0;
        }
        long j = this.zze;
        if (j == 0) {
            return -1;
        }
        if (j != -1) {
            try {
                i2 = (int) Math.min(j, i2);
            } catch (IOException e) {
                throw new zzth(e, 2000);
            }
        }
        FileInputStream fileInputStream = this.zzd;
        int i3 = zzfn.zza;
        int read = fileInputStream.read(bArr, i, i2);
        if (read == -1) {
            return -1;
        }
        long j2 = this.zze;
        if (j2 != -1) {
            this.zze = j2 - read;
        }
        zzc(read);
        return read;
    }

    @Override // com.google.android.gms.internal.ads.zzdi
    public final long zzh(zzdm zzdmVar) throws zzth {
        int i;
        IOException e;
        AssetFileDescriptor assetFileDescriptor;
        long j;
        try {
            try {
                Uri uri = zzdmVar.zza;
                this.zzb = uri;
                zze(zzdmVar);
                if (DefaultDataSource.SCHEME_CONTENT.equals(zzdmVar.zza.getScheme())) {
                    Bundle bundle = new Bundle();
                    if (zzfn.zza >= 31) {
                        zztg.zza(bundle);
                    }
                    assetFileDescriptor = this.zza.openTypedAssetFileDescriptor(uri, "*/*", bundle);
                } else {
                    assetFileDescriptor = this.zza.openAssetFileDescriptor(uri, SsManifestParser.StreamIndexParser.KEY_FRAGMENT_REPEAT_COUNT);
                }
                this.zzc = assetFileDescriptor;
                if (assetFileDescriptor != null) {
                    long length = assetFileDescriptor.getLength();
                    FileInputStream fileInputStream = new FileInputStream(assetFileDescriptor.getFileDescriptor());
                    this.zzd = fileInputStream;
                    int i2 = (length > (-1L) ? 1 : (length == (-1L) ? 0 : -1));
                    if (i2 != 0 && zzdmVar.zzf > length) {
                        throw new zzth(null, 2008);
                    }
                    long startOffset = assetFileDescriptor.getStartOffset();
                    long skip = fileInputStream.skip(zzdmVar.zzf + startOffset) - startOffset;
                    if (skip == zzdmVar.zzf) {
                        if (i2 == 0) {
                            FileChannel channel = fileInputStream.getChannel();
                            long size = channel.size();
                            if (size == 0) {
                                this.zze = -1L;
                                j = -1;
                            } else {
                                j = size - channel.position();
                                this.zze = j;
                                if (j < 0) {
                                    throw new zzth(null, 2008);
                                }
                            }
                        } else {
                            j = length - skip;
                            this.zze = j;
                            if (j < 0) {
                                throw new zzth(null, 2008);
                            }
                        }
                        long j2 = zzdmVar.zzg;
                        if (j2 != -1) {
                            if (j != -1) {
                                j2 = Math.min(j, j2);
                            }
                            this.zze = j2;
                        }
                        this.zzf = true;
                        zzf(zzdmVar);
                        long j3 = zzdmVar.zzg;
                        return j3 != -1 ? j3 : this.zze;
                    }
                    throw new zzth(null, 2008);
                }
                String valueOf = String.valueOf(uri);
                StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 36);
                sb.append("Could not open file descriptor for: ");
                sb.append(valueOf);
                i = 2000;
                try {
                    throw new zzth(new IOException(sb.toString()), 2000);
                } catch (IOException e2) {
                    e = e2;
                    if (true == (e instanceof FileNotFoundException)) {
                        i = 2005;
                    }
                    throw new zzth(e, i);
                }
            } catch (zzth e3) {
                throw e3;
            }
        } catch (IOException e4) {
            e = e4;
            i = 2000;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzdi
    @Nullable
    public final Uri zzi() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.ads.zzdi
    public final void zzj() throws zzth {
        this.zzb = null;
        try {
            try {
                FileInputStream fileInputStream = this.zzd;
                if (fileInputStream != null) {
                    fileInputStream.close();
                }
                this.zzd = null;
                try {
                    try {
                        AssetFileDescriptor assetFileDescriptor = this.zzc;
                        if (assetFileDescriptor != null) {
                            assetFileDescriptor.close();
                        }
                    } finally {
                        this.zzc = null;
                        if (this.zzf) {
                            this.zzf = false;
                            zzd();
                        }
                    }
                } catch (IOException e) {
                    throw new zzth(e, 2000);
                }
            } catch (IOException e2) {
                throw new zzth(e2, 2000);
            }
        } catch (Throwable th) {
            this.zzd = null;
            try {
                try {
                    AssetFileDescriptor assetFileDescriptor2 = this.zzc;
                    if (assetFileDescriptor2 != null) {
                        assetFileDescriptor2.close();
                    }
                    this.zzc = null;
                    if (this.zzf) {
                        this.zzf = false;
                        zzd();
                    }
                    throw th;
                } catch (IOException e3) {
                    throw new zzth(e3, 2000);
                }
            } catch (Throwable th2) {
                this.zzc = null;
                if (this.zzf) {
                    this.zzf = false;
                    zzd();
                }
                throw th2;
            }
        }
    }
}
