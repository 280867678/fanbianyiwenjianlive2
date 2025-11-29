package com.google.android.gms.internal;

import android.content.Context;
import com.google.android.gms.common.internal.zzbq;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.UUID;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;

public final class zzaqu extends zzaqa {
    private volatile String zzdrv;
    private Future<String> zzdve;

    protected zzaqu(zzaqc zzaqc) {
        super(zzaqc);
    }

    /* JADX WARNING: Removed duplicated region for block: B:39:0x0076 A[SYNTHETIC, Splitter:B:39:0x0076] */
    /* JADX WARNING: Removed duplicated region for block: B:46:0x0082 A[SYNTHETIC, Splitter:B:46:0x0082] */
    /* JADX WARNING: Removed duplicated region for block: B:55:0x008e A[SYNTHETIC, Splitter:B:55:0x008e] */
    private final String zzbn(Context context) {
        FileInputStream fileInputStream;
        Throwable th;
        Object e;
        zzbq.zzgn("ClientId should be loaded from worker thread");
        try {
            fileInputStream = context.openFileInput("gaClientId");
            try {
                byte[] bArr = new byte[36];
                int read = fileInputStream.read(bArr, 0, 36);
                if (fileInputStream.available() > 0) {
                    zzdx("clientId file seems corrupted, deleting it.");
                    fileInputStream.close();
                    context.deleteFile("gaClientId");
                    if (fileInputStream != null) {
                        try {
                            fileInputStream.close();
                        } catch (IOException e2) {
                            zze("Failed to close client id reading stream", e2);
                        }
                    }
                    return null;
                } else if (read < 14) {
                    zzdx("clientId file is empty, deleting it.");
                    fileInputStream.close();
                    context.deleteFile("gaClientId");
                    if (fileInputStream != null) {
                        try {
                            fileInputStream.close();
                        } catch (IOException e3) {
                            zze("Failed to close client id reading stream", e3);
                        }
                    }
                    return null;
                } else {
                    fileInputStream.close();
                    String str = new String(bArr, 0, read);
                    zza("Read client id from disk", str);
                    if (fileInputStream != null) {
                        try {
                            fileInputStream.close();
                        } catch (IOException e4) {
                            zze("Failed to close client id reading stream", e4);
                        }
                    }
                    return str;
                }
            } catch (FileNotFoundException unused) {
                if (fileInputStream != null) {
                }
                return null;
            } catch (IOException e5) {
                e = e5;
                try {
                    zze("Error reading client id file, deleting it", e);
                    context.deleteFile("gaClientId");
                    if (fileInputStream != null) {
                    }
                    return null;
                } catch (Throwable th2) {
                    th = th2;
                    if (fileInputStream != null) {
                    }
                    throw th;
                }
            }
        } catch (FileNotFoundException unused2) {
            fileInputStream = null;
            if (fileInputStream != null) {
                try {
                    fileInputStream.close();
                } catch (IOException e6) {
                    zze("Failed to close client id reading stream", e6);
                }
            }
            return null;
        } catch (IOException e7) {
            e = e7;
            fileInputStream = null;
            zze("Error reading client id file, deleting it", e);
            context.deleteFile("gaClientId");
            if (fileInputStream != null) {
                try {
                    fileInputStream.close();
                } catch (IOException e8) {
                    zze("Failed to close client id reading stream", e8);
                }
            }
            return null;
        } catch (Throwable th3) {
            th = th3;
            fileInputStream = null;
            if (fileInputStream != null) {
                try {
                    fileInputStream.close();
                } catch (IOException e9) {
                    zze("Failed to close client id reading stream", e9);
                }
            }
            throw th;
        }
    }

    private final boolean zzs(Context context, String str) {
        zzbq.zzgm(str);
        zzbq.zzgn("ClientId should be saved from worker thread");
        FileOutputStream fileOutputStream = null;
        try {
            zza("Storing clientId", str);
            fileOutputStream = context.openFileOutput("gaClientId", 0);
            fileOutputStream.write(str.getBytes());
            if (fileOutputStream == null) {
                return true;
            }
            try {
                fileOutputStream.close();
                return true;
            } catch (IOException e) {
                zze("Failed to close clientId writing stream", e);
                return true;
            }
        } catch (FileNotFoundException e2) {
            zze("Error creating clientId file", e2);
            if (fileOutputStream != null) {
                try {
                    fileOutputStream.close();
                } catch (IOException e3) {
                    zze("Failed to close clientId writing stream", e3);
                }
            }
            return false;
        } catch (IOException e4) {
            zze("Error writing to clientId file", e4);
            if (fileOutputStream != null) {
                try {
                    fileOutputStream.close();
                } catch (IOException e5) {
                    zze("Failed to close clientId writing stream", e5);
                }
            }
            return false;
        } catch (Throwable th) {
            if (fileOutputStream != null) {
                try {
                    fileOutputStream.close();
                } catch (IOException e6) {
                    zze("Failed to close clientId writing stream", e6);
                }
            }
            throw th;
        }
    }

    /* access modifiers changed from: private */
    public final String zzyn() {
        String lowerCase = UUID.randomUUID().toString().toLowerCase();
        try {
            return !zzs(zzwv().getContext(), lowerCase) ? "0" : lowerCase;
        } catch (Exception e) {
            zze("Error saving clientId file", e);
            return "0";
        }
    }

    /* access modifiers changed from: protected */
    @Override // com.google.android.gms.internal.zzaqa
    public final void zzvf() {
    }

    /* JADX WARNING: Removed duplicated region for block: B:17:0x003e  */
    public final String zzyk() {
        String str;
        zzxf();
        synchronized (this) {
            if (this.zzdrv == null) {
                this.zzdve = zzwv().zza(new zzaqv(this));
            }
            if (this.zzdve != null) {
                try {
                    this.zzdrv = this.zzdve.get();
                } catch (InterruptedException e) {
                    zzd("ClientId loading or generation was interrupted", e);
                    str = "0";
                } catch (ExecutionException e2) {
                    zze("Failed to load or generate client id", e2);
                    str = "0";
                }
                if (this.zzdrv == null) {
                    this.zzdrv = "0";
                }
                zza("Loaded clientId", this.zzdrv);
                this.zzdve = null;
            }
            String str2 = this.zzdrv;
        }
        return str2;
        this.zzdrv = str;
        if (this.zzdrv == null) {
        }
        zza("Loaded clientId", this.zzdrv);
        this.zzdve = null;
        String str22 = this.zzdrv;
        return str22;
    }

    /* access modifiers changed from: package-private */
    public final String zzyl() {
        synchronized (this) {
            this.zzdrv = null;
            this.zzdve = zzwv().zza(new zzaqw(this));
        }
        return zzyk();
    }

    /* access modifiers changed from: package-private */
    public final String zzym() {
        String zzbn = zzbn(zzwv().getContext());
        return zzbn == null ? zzyn() : zzbn;
    }
}
