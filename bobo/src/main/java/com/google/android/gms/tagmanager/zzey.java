package com.google.android.gms.tagmanager;

import android.content.Context;
import android.content.res.Resources;
import com.google.android.gms.internal.zzbo;
import com.google.android.gms.internal.zzdiy;
import com.google.android.gms.internal.zzdja;
import com.google.android.gms.internal.zzdje;
import com.google.android.gms.internal.zzdji;
import com.google.android.gms.internal.zzfjr;
import com.google.android.gms.internal.zzfjs;
import com.google.android.gms.tagmanager.zzei;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import org.json.JSONException;

/* access modifiers changed from: package-private */
public final class zzey implements zzah {
    private final Context mContext;
    private final ExecutorService zzieo = Executors.newSingleThreadExecutor();
    private final String zzkdd;
    private zzdi<zzdiy> zzkic;

    zzey(Context context, String str) {
        this.mContext = context;
        this.zzkdd = str;
    }

    private static zzdje zza(ByteArrayOutputStream byteArrayOutputStream) {
        try {
            return zzdb.zzls(byteArrayOutputStream.toString("UTF-8"));
        } catch (UnsupportedEncodingException unused) {
            zzdj.zzbx("Failed to convert binary resource to string for JSON parsing; the file format is not UTF-8 format.");
            return null;
        } catch (JSONException unused2) {
            zzdj.zzcu("Failed to extract the container from the resource file. Resource is a UTF-8 encoded string but doesn't contain a JSON container");
            return null;
        }
    }

    private final File zzbfu() {
        String valueOf = String.valueOf(this.zzkdd);
        return new File(this.mContext.getDir("google_tagmanager", 0), valueOf.length() != 0 ? "resource_".concat(valueOf) : new String("resource_"));
    }

    private static zzdje zzw(byte[] bArr) {
        try {
            zzdje zza = zzdja.zza((zzbo) zzfjs.zza(new zzbo(), bArr));
            if (zza != null) {
                zzdj.v("The container was successfully loaded from the resource (using binary file)");
            }
            return zza;
        } catch (zzfjr unused) {
            zzdj.e("The resource file is corrupted. The container cannot be extracted from the binary file");
            return null;
        } catch (zzdji unused2) {
            zzdj.zzcu("The resource file is invalid. The container from the binary file is invalid");
            return null;
        }
    }

    @Override // com.google.android.gms.common.api.Releasable
    public final synchronized void release() {
        this.zzieo.shutdown();
    }

    @Override // com.google.android.gms.tagmanager.zzah
    public final void zza(zzdiy zzdiy) {
        this.zzieo.execute(new zzfa(this, zzdiy));
    }

    @Override // com.google.android.gms.tagmanager.zzah
    public final void zza(zzdi<zzdiy> zzdi) {
        this.zzkic = zzdi;
    }

    /* access modifiers changed from: package-private */
    public final boolean zzb(zzdiy zzdiy) {
        File zzbfu = zzbfu();
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(zzbfu);
            try {
                fileOutputStream.write(zzfjs.zzc(zzdiy));
                try {
                    fileOutputStream.close();
                    return true;
                } catch (IOException unused) {
                    zzdj.zzcu("error closing stream for writing resource to disk");
                    return true;
                }
            } catch (IOException unused2) {
                zzdj.zzcu("Error writing resource to disk. Removing resource from disk.");
                zzbfu.delete();
                try {
                    fileOutputStream.close();
                } catch (IOException unused3) {
                    zzdj.zzcu("error closing stream for writing resource to disk");
                }
                return false;
            } catch (Throwable th) {
                try {
                    fileOutputStream.close();
                } catch (IOException unused4) {
                    zzdj.zzcu("error closing stream for writing resource to disk");
                }
                throw th;
            }
        } catch (FileNotFoundException unused5) {
            zzdj.e("Error opening resource file for writing");
            return false;
        }
    }

    @Override // com.google.android.gms.tagmanager.zzah
    public final void zzbec() {
        this.zzieo.execute(new zzez(this));
    }

    /* access modifiers changed from: package-private */
    /* JADX WARNING: Missing exception handler attribute for start block: B:22:0x0074 */
    public final void zzbft() {
        if (this.zzkic != null) {
            zzdj.v("Attempting to load resource from disk");
            if ((zzei.zzbfo().zzbfp() == zzei.zza.CONTAINER || zzei.zzbfo().zzbfp() == zzei.zza.CONTAINER_DEBUG) && this.zzkdd.equals(zzei.zzbfo().getContainerId())) {
                this.zzkic.zzei(zzda.zzkgo);
                return;
            }
            try {
                FileInputStream fileInputStream = new FileInputStream(zzbfu());
                try {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    zzdja.zzb(fileInputStream, byteArrayOutputStream);
                    zzdiy zzdiy = (zzdiy) zzfjs.zza(new zzdiy(), byteArrayOutputStream.toByteArray());
                    if (zzdiy.zzyi == null) {
                        if (zzdiy.zzkto == null) {
                            throw new IllegalArgumentException("Resource and SupplementedResource are NULL.");
                        }
                    }
                    this.zzkic.onSuccess(zzdiy);
                } catch (IOException unused) {
                    this.zzkic.zzei(zzda.zzkgp);
                    zzdj.zzcu("Failed to read the resource from disk");
                } catch (IllegalArgumentException unknown) {
                    try {
                        this.zzkic.zzei(zzda.zzkgp);
                        zzdj.zzcu("Failed to read the resource from disk. The resource is inconsistent");
                    } catch (Throwable th) {
                        try {
                            fileInputStream.close();
                        } catch (IOException unused2) {
                            zzdj.zzcu("Error closing stream for reading resource from disk");
                        }
                        throw th;
                    }
                }
                try {
                    fileInputStream.close();
                } catch (IOException unused3) {
                    zzdj.zzcu("Error closing stream for reading resource from disk");
                }
                zzdj.v("The Disk resource was successfully read.");
            } catch (FileNotFoundException unused4) {
                zzdj.zzbx("Failed to find the resource in the disk");
                this.zzkic.zzei(zzda.zzkgo);
            }
        } else {
            throw new IllegalStateException("Callback must be set before execute");
        }
    }

    @Override // com.google.android.gms.tagmanager.zzah
    public final zzdje zzej(int i) {
        String sb;
        try {
            InputStream openRawResource = this.mContext.getResources().openRawResource(i);
            String resourceName = this.mContext.getResources().getResourceName(i);
            StringBuilder sb2 = new StringBuilder(String.valueOf(resourceName).length() + 66);
            sb2.append("Attempting to load a container from the resource ID ");
            sb2.append(i);
            sb2.append(" (");
            sb2.append(resourceName);
            sb2.append(")");
            zzdj.v(sb2.toString());
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                zzdja.zzb(openRawResource, byteArrayOutputStream);
                zzdje zza = zza(byteArrayOutputStream);
                if (zza == null) {
                    return zzw(byteArrayOutputStream.toByteArray());
                }
                zzdj.v("The container was successfully loaded from the resource (using JSON file format)");
                return zza;
            } catch (IOException unused) {
                String resourceName2 = this.mContext.getResources().getResourceName(i);
                StringBuilder sb3 = new StringBuilder(String.valueOf(resourceName2).length() + 67);
                sb3.append("Error reading the default container with resource ID ");
                sb3.append(i);
                sb3.append(" (");
                sb3.append(resourceName2);
                sb3.append(")");
                sb = sb3.toString();
                zzdj.zzcu(sb);
                return null;
            }
        } catch (Resources.NotFoundException unused2) {
            StringBuilder sb4 = new StringBuilder(98);
            sb4.append("Failed to load the container. No default container resource found with the resource ID ");
            sb4.append(i);
            sb = sb4.toString();
            zzdj.zzcu(sb);
            return null;
        }
    }
}
