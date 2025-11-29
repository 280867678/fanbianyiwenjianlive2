package com.google.android.datatransport.cct.p336a;

import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import com.google.firebase.encoders.config.Configurator;
import com.google.firebase.encoders.config.EncoderConfig;
import com.lody.virtual.client.ipc.ServiceManagerNative;
import java.io.IOException;

/* renamed from: com.google.android.datatransport.cct.a.zzb */
/* loaded from: classes.dex */
public final class zzb implements Configurator {

    /* renamed from: a */
    public static final Configurator f13314a = new zzb();

    /* renamed from: com.google.android.datatransport.cct.a.zzb$zza */
    /* loaded from: classes.dex */
    private static final class zza implements ObjectEncoder<com.google.android.datatransport.cct.p336a.zza> {

        /* renamed from: a */
        public static final zza f13315a = new zza();

        @Override // com.google.firebase.encoders.Encoder
        /* renamed from: a */
        public void mo15633a(Object obj, ObjectEncoderContext objectEncoderContext) throws IOException {
            com.google.android.datatransport.cct.p336a.zza zzaVar = (com.google.android.datatransport.cct.p336a.zza) obj;
            ObjectEncoderContext objectEncoderContext2 = objectEncoderContext;
            objectEncoderContext2.mo15622a("sdkVersion", zzaVar.mo31165i());
            objectEncoderContext2.mo15622a("model", zzaVar.mo31168f());
            objectEncoderContext2.mo15622a("hardware", zzaVar.mo31170d());
            objectEncoderContext2.mo15622a(ServiceManagerNative.DEVICE, zzaVar.mo31172b());
            objectEncoderContext2.mo15622a("product", zzaVar.mo31166h());
            objectEncoderContext2.mo15622a("osBuild", zzaVar.mo31167g());
            objectEncoderContext2.mo15622a("manufacturer", zzaVar.mo31169e());
            objectEncoderContext2.mo15622a("fingerprint", zzaVar.mo31171c());
        }
    }

    /* renamed from: com.google.android.datatransport.cct.a.zzb$zzb  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    private static final class C5457zzb implements ObjectEncoder<zzo> {

        /* renamed from: a */
        public static final C5457zzb f13316a = new C5457zzb();

        @Override // com.google.firebase.encoders.Encoder
        /* renamed from: a */
        public void mo15633a(Object obj, ObjectEncoderContext objectEncoderContext) throws IOException {
            objectEncoderContext.mo15622a("logRequest", ((zzo) obj).mo31153a());
        }
    }

    /* renamed from: com.google.android.datatransport.cct.a.zzb$zzc */
    /* loaded from: classes.dex */
    private static final class zzc implements ObjectEncoder<zzp> {

        /* renamed from: a */
        public static final zzc f13317a = new zzc();

        @Override // com.google.firebase.encoders.Encoder
        /* renamed from: a */
        public void mo15633a(Object obj, ObjectEncoderContext objectEncoderContext) throws IOException {
            zzp zzpVar = (zzp) obj;
            ObjectEncoderContext objectEncoderContext2 = objectEncoderContext;
            objectEncoderContext2.mo15622a("clientType", zzpVar.mo31149c());
            objectEncoderContext2.mo15622a("androidClientInfo", zzpVar.mo31150b());
        }
    }

    /* renamed from: com.google.android.datatransport.cct.a.zzb$zzd */
    /* loaded from: classes.dex */
    private static final class zzd implements ObjectEncoder<zzq> {

        /* renamed from: a */
        public static final zzd f13318a = new zzd();

        @Override // com.google.firebase.encoders.Encoder
        /* renamed from: a */
        public void mo15633a(Object obj, ObjectEncoderContext objectEncoderContext) throws IOException {
            zzq zzqVar = (zzq) obj;
            ObjectEncoderContext objectEncoderContext2 = objectEncoderContext;
            objectEncoderContext2.mo15623a("eventTimeMs", zzqVar.mo31142b());
            objectEncoderContext2.mo15622a("eventCode", zzqVar.mo31145a());
            objectEncoderContext2.mo15623a("eventUptimeMs", zzqVar.mo31141c());
            objectEncoderContext2.mo15622a("sourceExtension", zzqVar.mo31139e());
            objectEncoderContext2.mo15622a("sourceExtensionJsonProto3", zzqVar.mo31138f());
            objectEncoderContext2.mo15623a("timezoneOffsetSeconds", zzqVar.mo31137g());
            objectEncoderContext2.mo15622a("networkConnectionInfo", zzqVar.mo31140d());
        }
    }

    /* renamed from: com.google.android.datatransport.cct.a.zzb$zze */
    /* loaded from: classes.dex */
    private static final class zze implements ObjectEncoder<zzr> {

        /* renamed from: a */
        public static final zze f13319a = new zze();

        @Override // com.google.firebase.encoders.Encoder
        /* renamed from: a */
        public void mo15633a(Object obj, ObjectEncoderContext objectEncoderContext) throws IOException {
            zzr zzrVar = (zzr) obj;
            ObjectEncoderContext objectEncoderContext2 = objectEncoderContext;
            objectEncoderContext2.mo15623a("requestTimeMs", zzrVar.mo31124g());
            objectEncoderContext2.mo15623a("requestUptimeMs", zzrVar.mo31123h());
            objectEncoderContext2.mo15622a("clientInfo", zzrVar.mo31129b());
            objectEncoderContext2.mo15622a("logSource", zzrVar.mo31127d());
            objectEncoderContext2.mo15622a("logSourceName", zzrVar.mo31126e());
            objectEncoderContext2.mo15622a("logEvent", zzrVar.mo31128c());
            objectEncoderContext2.mo15622a("qosTier", zzrVar.mo31125f());
        }
    }

    /* renamed from: com.google.android.datatransport.cct.a.zzb$zzf */
    /* loaded from: classes.dex */
    private static final class zzf implements ObjectEncoder<zzt> {

        /* renamed from: a */
        public static final zzf f13320a = new zzf();

        @Override // com.google.firebase.encoders.Encoder
        /* renamed from: a */
        public void mo15633a(Object obj, ObjectEncoderContext objectEncoderContext) throws IOException {
            zzt zztVar = (zzt) obj;
            ObjectEncoderContext objectEncoderContext2 = objectEncoderContext;
            objectEncoderContext2.mo15622a("networkType", zztVar.mo31108c());
            objectEncoderContext2.mo15622a("mobileSubtype", zztVar.mo31109b());
        }
    }

    @Override // com.google.firebase.encoders.config.Configurator
    /* renamed from: a */
    public void mo15651a(EncoderConfig<?> encoderConfig) {
        encoderConfig.mo15646a(zzo.class, C5457zzb.f13316a);
        encoderConfig.mo15646a(com.google.android.datatransport.cct.p336a.zze.class, C5457zzb.f13316a);
        encoderConfig.mo15646a(zzr.class, zze.f13319a);
        encoderConfig.mo15646a(zzk.class, zze.f13319a);
        encoderConfig.mo15646a(zzp.class, zzc.f13317a);
        encoderConfig.mo15646a(zzg.class, zzc.f13317a);
        encoderConfig.mo15646a(com.google.android.datatransport.cct.p336a.zza.class, zza.f13315a);
        encoderConfig.mo15646a(com.google.android.datatransport.cct.p336a.zzd.class, zza.f13315a);
        encoderConfig.mo15646a(zzq.class, zzd.f13318a);
        encoderConfig.mo15646a(zzi.class, zzd.f13318a);
        encoderConfig.mo15646a(zzt.class, zzf.f13320a);
        encoderConfig.mo15646a(zzn.class, zzf.f13320a);
    }
}
