package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.logging.Level;
import java.util.logging.Logger;

/* loaded from: classes6.dex */
public final class zzfza {
    public static final Logger zza = Logger.getLogger(zzfza.class.getName());
    public static final ConcurrentMap<String, zzfyz> zzb = new ConcurrentHashMap();
    public static final ConcurrentMap<String, zzfyy> zzc = new ConcurrentHashMap();
    public static final ConcurrentMap<String, Boolean> zzd = new ConcurrentHashMap();
    public static final ConcurrentMap<String, zzfxv<?>> zze = new ConcurrentHashMap();
    public static final ConcurrentMap<Class<?>, zzfys<?, ?>> zzf = new ConcurrentHashMap();
    public static final ConcurrentMap<String, zzfyd> zzg = new ConcurrentHashMap();

    @Deprecated
    public static zzfxv<?> zza(String str) throws GeneralSecurityException {
        if (str != null) {
            zzfxv<?> zzfxvVar = zze.get(str.toLowerCase(Locale.US));
            if (zzfxvVar != null) {
                return zzfxvVar;
            }
            String format = String.format("no catalogue found for %s. ", str);
            if (str.toLowerCase(Locale.US).startsWith("tinkaead")) {
                format = String.valueOf(format).concat("Maybe call AeadConfig.register().");
            }
            if (str.toLowerCase(Locale.US).startsWith("tinkdeterministicaead")) {
                format = String.valueOf(format).concat("Maybe call DeterministicAeadConfig.register().");
            } else if (str.toLowerCase(Locale.US).startsWith("tinkstreamingaead")) {
                format = String.valueOf(format).concat("Maybe call StreamingAeadConfig.register().");
            } else if (str.toLowerCase(Locale.US).startsWith("tinkhybriddecrypt") || str.toLowerCase(Locale.US).startsWith("tinkhybridencrypt")) {
                format = String.valueOf(format).concat("Maybe call HybridConfig.register().");
            } else if (str.toLowerCase(Locale.US).startsWith("tinkmac")) {
                format = String.valueOf(format).concat("Maybe call MacConfig.register().");
            } else if (str.toLowerCase(Locale.US).startsWith("tinkpublickeysign") || str.toLowerCase(Locale.US).startsWith("tinkpublickeyverify")) {
                format = String.valueOf(format).concat("Maybe call SignatureConfig.register().");
            } else if (str.toLowerCase(Locale.US).startsWith("tink")) {
                format = String.valueOf(format).concat("Maybe call TinkConfig.register().");
            }
            throw new GeneralSecurityException(format);
        }
        throw new IllegalArgumentException("catalogueName must be non-null.");
    }

    public static zzfya<?> zzb(String str) throws GeneralSecurityException {
        return zzp(str).zzb();
    }

    public static synchronized zzgff zzc(zzgfi zzgfiVar) throws GeneralSecurityException {
        zzgff zza2;
        synchronized (zzfza.class) {
            zzfya<?> zzb2 = zzb(zzgfiVar.zzf());
            if (zzd.get(zzgfiVar.zzf()).booleanValue()) {
                zza2 = zzb2.zza(zzgfiVar.zze());
            } else {
                String valueOf = String.valueOf(zzgfiVar.zzf());
                throw new GeneralSecurityException(valueOf.length() != 0 ? "newKey-operation not permitted for key type ".concat(valueOf) : new String("newKey-operation not permitted for key type "));
            }
        }
        return zza2;
    }

    public static synchronized zzglv zzd(zzgfi zzgfiVar) throws GeneralSecurityException {
        zzglv zzb2;
        synchronized (zzfza.class) {
            zzfya<?> zzb3 = zzb(zzgfiVar.zzf());
            if (zzd.get(zzgfiVar.zzf()).booleanValue()) {
                zzb2 = zzb3.zzb(zzgfiVar.zze());
            } else {
                String valueOf = String.valueOf(zzgfiVar.zzf());
                throw new GeneralSecurityException(valueOf.length() != 0 ? "newKey-operation not permitted for key type ".concat(valueOf) : new String("newKey-operation not permitted for key type "));
            }
        }
        return zzb2;
    }

    public static Class<?> zze(Class<?> cls) {
        zzfys<?, ?> zzfysVar = zzf.get(cls);
        if (zzfysVar == null) {
            return null;
        }
        return zzfysVar.zza();
    }

    public static <P> P zzf(zzgff zzgffVar, Class<P> cls) throws GeneralSecurityException {
        return (P) zzq(zzgffVar.zzf(), zzgffVar.zze(), cls);
    }

    public static <P> P zzg(String str, zzglv zzglvVar, Class<P> cls) throws GeneralSecurityException {
        return (P) zzo(str, cls).zze(zzglvVar);
    }

    public static <P> P zzh(String str, byte[] bArr, Class<P> cls) throws GeneralSecurityException {
        return (P) zzq(str, zzgjf.zzv(bArr), cls);
    }

    public static <B, P> P zzi(zzfyr<B> zzfyrVar, Class<P> cls) throws GeneralSecurityException {
        zzfys<?, ?> zzfysVar = zzf.get(cls);
        if (zzfysVar == null) {
            String valueOf = String.valueOf(zzfyrVar.zzd().getName());
            throw new GeneralSecurityException(valueOf.length() != 0 ? "No wrapper found for ".concat(valueOf) : new String("No wrapper found for "));
        } else if (zzfysVar.zza().equals(zzfyrVar.zzd())) {
            return (P) zzfysVar.zzc(zzfyrVar);
        } else {
            String obj = zzfysVar.zza().toString();
            String obj2 = zzfyrVar.zzd().toString();
            StringBuilder sb = new StringBuilder(obj.length() + 44 + obj2.length());
            sb.append("Wrong input primitive class, expected ");
            sb.append(obj);
            sb.append(", got ");
            sb.append(obj2);
            throw new GeneralSecurityException(sb.toString());
        }
    }

    public static synchronized Map<String, zzfyd> zzj() {
        Map<String, zzfyd> unmodifiableMap;
        synchronized (zzfza.class) {
            unmodifiableMap = Collections.unmodifiableMap(zzg);
        }
        return unmodifiableMap;
    }

    public static synchronized <KeyProtoT extends zzglv, PublicKeyProtoT extends zzglv> void zzk(zzfyu<KeyProtoT, PublicKeyProtoT> zzfyuVar, zzfyi<PublicKeyProtoT> zzfyiVar, boolean z) throws GeneralSecurityException {
        Class<?> zzd2;
        synchronized (zzfza.class) {
            zzr("type.googleapis.com/google.crypto.tink.EciesAeadHkdfPrivateKey", zzfyuVar.getClass(), zzfyuVar.zza().zzd(), true);
            zzr("type.googleapis.com/google.crypto.tink.EciesAeadHkdfPublicKey", zzfyiVar.getClass(), Collections.emptyMap(), false);
            if (!zzgak.zza(1)) {
                String valueOf = String.valueOf(zzfyuVar.getClass());
                StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 61);
                sb.append("failed to register key manager ");
                sb.append(valueOf);
                sb.append(" as it is not FIPS compatible.");
                throw new GeneralSecurityException(sb.toString());
            } else if (zzgak.zza(1)) {
                if (zzb.containsKey("type.googleapis.com/google.crypto.tink.EciesAeadHkdfPrivateKey") && (zzd2 = zzb.get("type.googleapis.com/google.crypto.tink.EciesAeadHkdfPrivateKey").zzd()) != null && !zzd2.getName().equals(zzfyiVar.getClass().getName())) {
                    zza.logp(Level.WARNING, "com.google.crypto.tink.Registry", "registerAsymmetricKeyManagers", "Attempted overwrite of a registered key manager for key type type.googleapis.com/google.crypto.tink.EciesAeadHkdfPrivateKey with inconsistent public key type type.googleapis.com/google.crypto.tink.EciesAeadHkdfPublicKey");
                    throw new GeneralSecurityException(String.format("public key manager corresponding to %s is already registered with %s, cannot be re-registered with %s", zzfyuVar.getClass().getName(), zzd2.getName(), zzfyiVar.getClass().getName()));
                }
                if (!zzb.containsKey("type.googleapis.com/google.crypto.tink.EciesAeadHkdfPrivateKey") || zzb.get("type.googleapis.com/google.crypto.tink.EciesAeadHkdfPrivateKey").zzd() == null) {
                    zzb.put("type.googleapis.com/google.crypto.tink.EciesAeadHkdfPrivateKey", new zzfyx(zzfyuVar, zzfyiVar));
                    zzc.put("type.googleapis.com/google.crypto.tink.EciesAeadHkdfPrivateKey", new zzfyy(zzfyuVar));
                    zzs("type.googleapis.com/google.crypto.tink.EciesAeadHkdfPrivateKey", zzfyuVar.zza().zzd());
                }
                zzd.put("type.googleapis.com/google.crypto.tink.EciesAeadHkdfPrivateKey", Boolean.TRUE);
                if (!zzb.containsKey("type.googleapis.com/google.crypto.tink.EciesAeadHkdfPublicKey")) {
                    zzb.put("type.googleapis.com/google.crypto.tink.EciesAeadHkdfPublicKey", new zzfyw(zzfyiVar));
                }
                zzd.put("type.googleapis.com/google.crypto.tink.EciesAeadHkdfPublicKey", Boolean.FALSE);
            } else {
                String valueOf2 = String.valueOf(zzfyiVar.getClass());
                StringBuilder sb2 = new StringBuilder(String.valueOf(valueOf2).length() + 61);
                sb2.append("failed to register key manager ");
                sb2.append(valueOf2);
                sb2.append(" as it is not FIPS compatible.");
                throw new GeneralSecurityException(sb2.toString());
            }
        }
    }

    public static synchronized <P> void zzl(zzfya<P> zzfyaVar, boolean z) throws GeneralSecurityException {
        synchronized (zzfza.class) {
            if (zzfyaVar != null) {
                String zzf2 = zzfyaVar.zzf();
                zzr(zzf2, zzfyaVar.getClass(), Collections.emptyMap(), z);
                zzb.putIfAbsent(zzf2, new zzfyv(zzfyaVar));
                zzd.put(zzf2, Boolean.valueOf(z));
            } else {
                throw new IllegalArgumentException("key manager must be non-null.");
            }
        }
    }

    public static synchronized <KeyProtoT extends zzglv> void zzm(zzfyi<KeyProtoT> zzfyiVar, boolean z) throws GeneralSecurityException {
        synchronized (zzfza.class) {
            String zzf2 = zzfyiVar.zzf();
            zzr(zzf2, zzfyiVar.getClass(), zzfyiVar.zza().zzd(), true);
            if (zzgak.zza(zzfyiVar.zzi())) {
                if (!zzb.containsKey(zzf2)) {
                    zzb.put(zzf2, new zzfyw(zzfyiVar));
                    zzc.put(zzf2, new zzfyy(zzfyiVar));
                    zzs(zzf2, zzfyiVar.zza().zzd());
                }
                zzd.put(zzf2, Boolean.TRUE);
            } else {
                String valueOf = String.valueOf(zzfyiVar.getClass());
                StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 61);
                sb.append("failed to register key manager ");
                sb.append(valueOf);
                sb.append(" as it is not FIPS compatible.");
                throw new GeneralSecurityException(sb.toString());
            }
        }
    }

    public static synchronized <B, P> void zzn(zzfys<B, P> zzfysVar) throws GeneralSecurityException {
        synchronized (zzfza.class) {
            if (zzfysVar != null) {
                Class<P> zzb2 = zzfysVar.zzb();
                if (zzf.containsKey(zzb2)) {
                    zzfys<?, ?> zzfysVar2 = zzf.get(zzb2);
                    if (!zzfysVar.getClass().getName().equals(zzfysVar2.getClass().getName())) {
                        zza.logp(Level.WARNING, "com.google.crypto.tink.Registry", "registerPrimitiveWrapper", "Attempted overwrite of a registered PrimitiveWrapper for type ".concat(zzb2.toString()));
                        throw new GeneralSecurityException(String.format("PrimitiveWrapper for primitive (%s) is already registered to be %s, cannot be re-registered with %s", zzb2.getName(), zzfysVar2.getClass().getName(), zzfysVar.getClass().getName()));
                    }
                }
                zzf.put(zzb2, zzfysVar);
            } else {
                throw new IllegalArgumentException("wrapper must be non-null");
            }
        }
    }

    public static <P> zzfya<P> zzo(String str, Class<P> cls) throws GeneralSecurityException {
        zzfyz zzp = zzp(str);
        if (zzp.zze().contains(cls)) {
            return zzp.zza(cls);
        }
        String name = cls.getName();
        String valueOf = String.valueOf(zzp.zzc());
        Set<Class<?>> zze2 = zzp.zze();
        StringBuilder sb = new StringBuilder();
        boolean z = true;
        for (Class<?> cls2 : zze2) {
            if (!z) {
                sb.append(", ");
            }
            sb.append(cls2.getCanonicalName());
            z = false;
        }
        String sb2 = sb.toString();
        StringBuilder sb3 = new StringBuilder(String.valueOf(name).length() + 77 + String.valueOf(valueOf).length() + sb2.length());
        sb3.append("Primitive type ");
        sb3.append(name);
        sb3.append(" not supported by key manager of type ");
        sb3.append(valueOf);
        sb3.append(", supported primitives: ");
        sb3.append(sb2);
        throw new GeneralSecurityException(sb3.toString());
    }

    public static synchronized zzfyz zzp(String str) throws GeneralSecurityException {
        zzfyz zzfyzVar;
        synchronized (zzfza.class) {
            if (!zzb.containsKey(str)) {
                String valueOf = String.valueOf(str);
                throw new GeneralSecurityException(valueOf.length() != 0 ? "No key manager found for key type ".concat(valueOf) : new String("No key manager found for key type "));
            }
            zzfyzVar = zzb.get(str);
        }
        return zzfyzVar;
    }

    public static <P> P zzq(String str, zzgjf zzgjfVar, Class<P> cls) throws GeneralSecurityException {
        return (P) zzo(str, cls).zzd(zzgjfVar);
    }

    public static synchronized <KeyProtoT extends zzglv, KeyFormatProtoT extends zzglv> void zzr(String str, Class cls, Map<String, zzfyf<KeyFormatProtoT>> map, boolean z) throws GeneralSecurityException {
        String str2;
        synchronized (zzfza.class) {
            zzfyz zzfyzVar = zzb.get(str);
            if (zzfyzVar != null && !zzfyzVar.zzc().equals(cls)) {
                Logger logger = zza;
                Level level = Level.WARNING;
                if (str.length() != 0) {
                    str2 = "Attempted overwrite of a registered key manager for key type ".concat(str);
                } else {
                    str2 = new String("Attempted overwrite of a registered key manager for key type ");
                }
                logger.logp(level, "com.google.crypto.tink.Registry", "ensureKeyManagerInsertable", str2);
                throw new GeneralSecurityException(String.format("typeUrl (%s) is already registered with %s, cannot be re-registered with %s", str, zzfyzVar.zzc().getName(), cls.getName()));
            } else if (z) {
                if (zzd.containsKey(str) && !zzd.get(str).booleanValue()) {
                    throw new GeneralSecurityException(str.length() != 0 ? "New keys are already disallowed for key type ".concat(str) : new String("New keys are already disallowed for key type "));
                } else if (zzb.containsKey(str)) {
                    for (Map.Entry<String, zzfyf<KeyFormatProtoT>> entry : map.entrySet()) {
                        if (!zzg.containsKey(entry.getKey())) {
                            String key = entry.getKey();
                            StringBuilder sb = new StringBuilder(String.valueOf(key).length() + 79 + str.length());
                            sb.append("Attempted to register a new key template ");
                            sb.append(key);
                            sb.append(" from an existing key manager of type ");
                            sb.append(str);
                            throw new GeneralSecurityException(sb.toString());
                        }
                    }
                } else {
                    for (Map.Entry<String, zzfyf<KeyFormatProtoT>> entry2 : map.entrySet()) {
                        if (zzg.containsKey(entry2.getKey())) {
                            String valueOf = String.valueOf(entry2.getKey());
                            throw new GeneralSecurityException(valueOf.length() != 0 ? "Attempted overwrite of a registered key template ".concat(valueOf) : new String("Attempted overwrite of a registered key template "));
                        }
                    }
                }
            }
        }
    }

    public static <KeyFormatProtoT extends zzglv> void zzs(String str, Map<String, zzfyf<KeyFormatProtoT>> map) {
        for (Map.Entry<String, zzfyf<KeyFormatProtoT>> entry : map.entrySet()) {
            zzg.put(entry.getKey(), zzfyd.zzd(str, entry.getValue().zza.zzar(), entry.getValue().zzb));
        }
    }
}
