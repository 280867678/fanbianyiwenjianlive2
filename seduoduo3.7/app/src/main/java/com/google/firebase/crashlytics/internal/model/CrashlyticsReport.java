package com.google.firebase.crashlytics.internal.model;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.firebase.crashlytics.internal.model.AutoValue_CrashlyticsReport;
import com.google.firebase.crashlytics.internal.model.AutoValue_CrashlyticsReport_CustomAttribute;
import com.google.firebase.crashlytics.internal.model.AutoValue_CrashlyticsReport_FilesPayload;
import com.google.firebase.crashlytics.internal.model.AutoValue_CrashlyticsReport_FilesPayload_File;
import com.google.firebase.crashlytics.internal.model.AutoValue_CrashlyticsReport_Session;
import com.google.firebase.crashlytics.internal.model.AutoValue_CrashlyticsReport_Session_Application;
import com.google.firebase.crashlytics.internal.model.AutoValue_CrashlyticsReport_Session_Device;
import com.google.firebase.crashlytics.internal.model.AutoValue_CrashlyticsReport_Session_Event;
import com.google.firebase.crashlytics.internal.model.AutoValue_CrashlyticsReport_Session_Event_Application;
import com.google.firebase.crashlytics.internal.model.AutoValue_CrashlyticsReport_Session_Event_Application_Execution;
import com.google.firebase.crashlytics.internal.model.AutoValue_CrashlyticsReport_Session_Event_Device;
import com.google.firebase.crashlytics.internal.model.AutoValue_CrashlyticsReport_Session_Event_Log;
import com.google.firebase.crashlytics.internal.model.AutoValue_CrashlyticsReport_Session_OperatingSystem;
import com.google.firebase.crashlytics.internal.model.AutoValue_CrashlyticsReport_Session_User;
import com.google.firebase.crashlytics.internal.model.C4037xfe724d07;
import com.google.firebase.crashlytics.internal.model.C4039xc2f5febc;
import com.google.firebase.crashlytics.internal.model.C4041x7c929f5b;
import com.google.firebase.crashlytics.internal.model.C4043x7e3e3ebd;
import com.google.firebase.crashlytics.internal.model.C4045xce3d994b;
import com.google.firebase.encoders.annotations.Encodable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.nio.charset.Charset;

@Encodable
/* loaded from: classes2.dex */
public abstract class CrashlyticsReport {

    /* renamed from: a */
    public static final Charset f27276a = Charset.forName("UTF-8");

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes2.dex */
    public @interface Architecture {
    }

    /* loaded from: classes2.dex */
    public static abstract class Builder {
        @NonNull
        /* renamed from: a */
        public abstract Builder mo16139a(int i);

        @NonNull
        /* renamed from: a */
        public abstract Builder mo16138a(FilesPayload filesPayload);

        @NonNull
        /* renamed from: a */
        public abstract Builder mo16137a(@NonNull Session session);

        @NonNull
        /* renamed from: a */
        public abstract Builder mo16136a(@NonNull String str);

        @NonNull
        /* renamed from: a */
        public abstract CrashlyticsReport mo16140a();

        @NonNull
        /* renamed from: b */
        public abstract Builder mo16135b(@NonNull String str);

        @NonNull
        /* renamed from: c */
        public abstract Builder mo16134c(@NonNull String str);

        @NonNull
        /* renamed from: d */
        public abstract Builder mo16133d(@NonNull String str);

        @NonNull
        /* renamed from: e */
        public abstract Builder mo16132e(@NonNull String str);
    }

    /* loaded from: classes2.dex */
    public static abstract class CustomAttribute {

        /* loaded from: classes2.dex */
        public static abstract class Builder {
            @NonNull
            /* renamed from: a */
            public abstract Builder mo16127a(@NonNull String str);

            @NonNull
            /* renamed from: a */
            public abstract CustomAttribute mo16128a();

            @NonNull
            /* renamed from: b */
            public abstract Builder mo16126b(@NonNull String str);
        }

        @NonNull
        /* renamed from: a */
        public static Builder m16131a() {
            return new AutoValue_CrashlyticsReport_CustomAttribute.Builder();
        }

        @NonNull
        /* renamed from: b */
        public abstract String mo16130b();

        @NonNull
        /* renamed from: c */
        public abstract String mo16129c();
    }

    /* loaded from: classes2.dex */
    public static abstract class FilesPayload {

        /* loaded from: classes2.dex */
        public static abstract class Builder {
            /* renamed from: a */
            public abstract Builder mo16121a(ImmutableList<File> immutableList);

            /* renamed from: a */
            public abstract Builder mo16120a(String str);

            /* renamed from: a */
            public abstract FilesPayload mo16122a();
        }

        /* loaded from: classes2.dex */
        public static abstract class File {

            /* loaded from: classes2.dex */
            public static abstract class Builder {
                /* renamed from: a */
                public abstract Builder mo16115a(String str);

                /* renamed from: a */
                public abstract Builder mo16114a(byte[] bArr);

                /* renamed from: a */
                public abstract File mo16116a();
            }

            @NonNull
            /* renamed from: a */
            public static Builder m16119a() {
                return new AutoValue_CrashlyticsReport_FilesPayload_File.Builder();
            }

            @NonNull
            /* renamed from: b */
            public abstract byte[] mo16118b();

            @NonNull
            /* renamed from: c */
            public abstract String mo16117c();
        }

        @NonNull
        /* renamed from: a */
        public static Builder m16125a() {
            return new AutoValue_CrashlyticsReport_FilesPayload.Builder();
        }

        @NonNull
        /* renamed from: b */
        public abstract ImmutableList<File> mo16124b();

        @Nullable
        /* renamed from: c */
        public abstract String mo16123c();
    }

    /* loaded from: classes2.dex */
    public static abstract class Session {

        /* loaded from: classes2.dex */
        public static abstract class Application {

            /* loaded from: classes2.dex */
            public static abstract class Builder {
                @NonNull
                /* renamed from: a */
                public abstract Builder mo16090a(@NonNull String str);

                @NonNull
                /* renamed from: a */
                public abstract Application mo16091a();

                @NonNull
                /* renamed from: b */
                public abstract Builder mo16089b(@NonNull String str);

                @NonNull
                /* renamed from: c */
                public abstract Builder mo16088c(@NonNull String str);

                @NonNull
                /* renamed from: d */
                public abstract Builder mo16087d(@NonNull String str);
            }

            /* loaded from: classes2.dex */
            public static abstract class Organization {

                /* loaded from: classes2.dex */
                public static abstract class Builder {
                }

                @NonNull
                /* renamed from: a */
                public abstract String mo16086a();
            }

            @NonNull
            /* renamed from: a */
            public static Builder m16097a() {
                return new AutoValue_CrashlyticsReport_Session_Application.Builder();
            }

            @Nullable
            /* renamed from: b */
            public abstract String mo16096b();

            @NonNull
            /* renamed from: c */
            public abstract String mo16095c();

            @Nullable
            /* renamed from: d */
            public abstract String mo16094d();

            @Nullable
            /* renamed from: e */
            public abstract Organization mo16093e();

            @NonNull
            /* renamed from: f */
            public abstract String mo16092f();
        }

        /* loaded from: classes2.dex */
        public static abstract class Builder {
            @NonNull
            /* renamed from: a */
            public abstract Builder mo16084a(int i);

            @NonNull
            /* renamed from: a */
            public abstract Builder mo16083a(long j);

            @NonNull
            /* renamed from: a */
            public abstract Builder mo16082a(@NonNull Application application);

            @NonNull
            /* renamed from: a */
            public abstract Builder mo16081a(@NonNull Device device);

            @NonNull
            /* renamed from: a */
            public abstract Builder mo16080a(@NonNull OperatingSystem operatingSystem);

            @NonNull
            /* renamed from: a */
            public abstract Builder mo16079a(@NonNull User user);

            @NonNull
            /* renamed from: a */
            public abstract Builder mo16078a(@NonNull ImmutableList<Event> immutableList);

            @NonNull
            /* renamed from: a */
            public abstract Builder mo16077a(@NonNull Long l);

            @NonNull
            /* renamed from: a */
            public abstract Builder mo16076a(@NonNull String str);

            @NonNull
            /* renamed from: a */
            public abstract Builder mo16075a(boolean z);

            @NonNull
            /* renamed from: a */
            public Builder m16074a(@NonNull byte[] bArr) {
                return mo16073b(new String(bArr, CrashlyticsReport.f27276a));
            }

            @NonNull
            /* renamed from: a */
            public abstract Session mo16085a();

            @NonNull
            /* renamed from: b */
            public abstract Builder mo16073b(@NonNull String str);
        }

        /* loaded from: classes2.dex */
        public static abstract class Device {

            /* loaded from: classes2.dex */
            public static abstract class Builder {
                @NonNull
                /* renamed from: a */
                public abstract Builder mo16061a(int i);

                @NonNull
                /* renamed from: a */
                public abstract Builder mo16060a(long j);

                @NonNull
                /* renamed from: a */
                public abstract Builder mo16059a(@NonNull String str);

                @NonNull
                /* renamed from: a */
                public abstract Builder mo16058a(boolean z);

                @NonNull
                /* renamed from: a */
                public abstract Device mo16062a();

                @NonNull
                /* renamed from: b */
                public abstract Builder mo16057b(int i);

                @NonNull
                /* renamed from: b */
                public abstract Builder mo16056b(long j);

                @NonNull
                /* renamed from: b */
                public abstract Builder mo16055b(@NonNull String str);

                @NonNull
                /* renamed from: c */
                public abstract Builder mo16054c(int i);

                @NonNull
                /* renamed from: c */
                public abstract Builder mo16053c(@NonNull String str);
            }

            @NonNull
            /* renamed from: a */
            public static Builder m16072a() {
                return new AutoValue_CrashlyticsReport_Session_Device.Builder();
            }

            @NonNull
            /* renamed from: b */
            public abstract int mo16071b();

            /* renamed from: c */
            public abstract int mo16070c();

            /* renamed from: d */
            public abstract long mo16069d();

            @NonNull
            /* renamed from: e */
            public abstract String mo16068e();

            @NonNull
            /* renamed from: f */
            public abstract String mo16067f();

            @NonNull
            /* renamed from: g */
            public abstract String mo16066g();

            /* renamed from: h */
            public abstract long mo16065h();

            /* renamed from: i */
            public abstract int mo16064i();

            /* renamed from: j */
            public abstract boolean mo16063j();
        }

        /* loaded from: classes2.dex */
        public static abstract class Event {

            /* loaded from: classes2.dex */
            public static abstract class Application {

                /* loaded from: classes2.dex */
                public static abstract class Builder {
                    @NonNull
                    /* renamed from: a */
                    public abstract Builder mo16038a(int i);

                    @NonNull
                    /* renamed from: a */
                    public abstract Builder mo16037a(@NonNull Execution execution);

                    @NonNull
                    /* renamed from: a */
                    public abstract Builder mo16036a(@NonNull ImmutableList<CustomAttribute> immutableList);

                    @NonNull
                    /* renamed from: a */
                    public abstract Builder mo16035a(@Nullable Boolean bool);

                    @NonNull
                    /* renamed from: a */
                    public abstract Application mo16039a();
                }

                /* loaded from: classes2.dex */
                public static abstract class Execution {

                    /* loaded from: classes2.dex */
                    public static abstract class BinaryImage {

                        /* loaded from: classes2.dex */
                        public static abstract class Builder {
                            @NonNull
                            /* renamed from: a */
                            public abstract Builder mo16022a(long j);

                            @NonNull
                            /* renamed from: a */
                            public abstract Builder mo16021a(@NonNull String str);

                            @NonNull
                            /* renamed from: a */
                            public Builder m16020a(@NonNull byte[] bArr) {
                                return mo16018b(new String(bArr, CrashlyticsReport.f27276a));
                            }

                            @NonNull
                            /* renamed from: a */
                            public abstract BinaryImage mo16023a();

                            @NonNull
                            /* renamed from: b */
                            public abstract Builder mo16019b(long j);

                            @NonNull
                            /* renamed from: b */
                            public abstract Builder mo16018b(@Nullable String str);
                        }

                        @NonNull
                        /* renamed from: a */
                        public static Builder m16029a() {
                            return new C4037xfe724d07.Builder();
                        }

                        @NonNull
                        /* renamed from: b */
                        public abstract long mo16028b();

                        @NonNull
                        /* renamed from: c */
                        public abstract String mo16027c();

                        /* renamed from: d */
                        public abstract long mo16026d();

                        @Nullable
                        @Encodable.Ignore
                        /* renamed from: e */
                        public abstract String mo16025e();

                        @Nullable
                        /* renamed from: f */
                        public byte[] m16024f() {
                            String e = mo16025e();
                            if (e != null) {
                                return e.getBytes(CrashlyticsReport.f27276a);
                            }
                            return null;
                        }
                    }

                    /* loaded from: classes2.dex */
                    public static abstract class Builder {
                        @NonNull
                        /* renamed from: a */
                        public abstract Builder mo16016a(@NonNull Exception exception);

                        @NonNull
                        /* renamed from: a */
                        public abstract Builder mo16015a(@NonNull Signal signal);

                        @NonNull
                        /* renamed from: a */
                        public abstract Builder mo16014a(@NonNull ImmutableList<BinaryImage> immutableList);

                        @NonNull
                        /* renamed from: a */
                        public abstract Execution mo16017a();

                        @NonNull
                        /* renamed from: b */
                        public abstract Builder mo16013b(@NonNull ImmutableList<Thread> immutableList);
                    }

                    /* loaded from: classes2.dex */
                    public static abstract class Exception {

                        /* loaded from: classes2.dex */
                        public static abstract class Builder {
                            @NonNull
                            /* renamed from: a */
                            public abstract Builder mo16005a(int i);

                            @NonNull
                            /* renamed from: a */
                            public abstract Builder mo16004a(@NonNull Exception exception);

                            @NonNull
                            /* renamed from: a */
                            public abstract Builder mo16003a(@NonNull ImmutableList<Thread.Frame> immutableList);

                            @NonNull
                            /* renamed from: a */
                            public abstract Builder mo16002a(@NonNull String str);

                            @NonNull
                            /* renamed from: a */
                            public abstract Exception mo16006a();

                            @NonNull
                            /* renamed from: b */
                            public abstract Builder mo16001b(@NonNull String str);
                        }

                        @NonNull
                        /* renamed from: a */
                        public static Builder m16012a() {
                            return new C4039xc2f5febc.Builder();
                        }

                        @Nullable
                        /* renamed from: b */
                        public abstract Exception mo16011b();

                        @NonNull
                        /* renamed from: c */
                        public abstract ImmutableList<Thread.Frame> mo16010c();

                        /* renamed from: d */
                        public abstract int mo16009d();

                        @Nullable
                        /* renamed from: e */
                        public abstract String mo16008e();

                        @NonNull
                        /* renamed from: f */
                        public abstract String mo16007f();
                    }

                    /* loaded from: classes2.dex */
                    public static abstract class Signal {

                        /* loaded from: classes2.dex */
                        public static abstract class Builder {
                            @NonNull
                            /* renamed from: a */
                            public abstract Builder mo15995a(long j);

                            @NonNull
                            /* renamed from: a */
                            public abstract Builder mo15994a(@NonNull String str);

                            @NonNull
                            /* renamed from: a */
                            public abstract Signal mo15996a();

                            @NonNull
                            /* renamed from: b */
                            public abstract Builder mo15993b(@NonNull String str);
                        }

                        @NonNull
                        /* renamed from: a */
                        public static Builder m16000a() {
                            return new C4041x7c929f5b.Builder();
                        }

                        @NonNull
                        /* renamed from: b */
                        public abstract long mo15999b();

                        @NonNull
                        /* renamed from: c */
                        public abstract String mo15998c();

                        @NonNull
                        /* renamed from: d */
                        public abstract String mo15997d();
                    }

                    /* loaded from: classes2.dex */
                    public static abstract class Thread {

                        /* loaded from: classes2.dex */
                        public static abstract class Builder {
                            @NonNull
                            /* renamed from: a */
                            public abstract Builder mo15987a(int i);

                            @NonNull
                            /* renamed from: a */
                            public abstract Builder mo15986a(@NonNull ImmutableList<Frame> immutableList);

                            @NonNull
                            /* renamed from: a */
                            public abstract Builder mo15985a(@NonNull String str);

                            @NonNull
                            /* renamed from: a */
                            public abstract Thread mo15988a();
                        }

                        /* loaded from: classes2.dex */
                        public static abstract class Frame {

                            /* loaded from: classes2.dex */
                            public static abstract class Builder {
                                @NonNull
                                /* renamed from: a */
                                public abstract Builder mo15977a(int i);

                                @NonNull
                                /* renamed from: a */
                                public abstract Builder mo15976a(long j);

                                @NonNull
                                /* renamed from: a */
                                public abstract Builder mo15975a(@NonNull String str);

                                @NonNull
                                /* renamed from: a */
                                public abstract Frame mo15978a();

                                @NonNull
                                /* renamed from: b */
                                public abstract Builder mo15974b(long j);

                                @NonNull
                                /* renamed from: b */
                                public abstract Builder mo15973b(@NonNull String str);
                            }

                            @NonNull
                            /* renamed from: a */
                            public static Builder m15984a() {
                                return new C4045xce3d994b.Builder();
                            }

                            @Nullable
                            /* renamed from: b */
                            public abstract String mo15983b();

                            /* renamed from: c */
                            public abstract int mo15982c();

                            /* renamed from: d */
                            public abstract long mo15981d();

                            /* renamed from: e */
                            public abstract long mo15980e();

                            @NonNull
                            /* renamed from: f */
                            public abstract String mo15979f();
                        }

                        @NonNull
                        /* renamed from: a */
                        public static Builder m15992a() {
                            return new C4043x7e3e3ebd.Builder();
                        }

                        @NonNull
                        /* renamed from: b */
                        public abstract ImmutableList<Frame> mo15991b();

                        /* renamed from: c */
                        public abstract int mo15990c();

                        @NonNull
                        /* renamed from: d */
                        public abstract String mo15989d();
                    }

                    @NonNull
                    /* renamed from: a */
                    public static Builder m16034a() {
                        return new AutoValue_CrashlyticsReport_Session_Event_Application_Execution.Builder();
                    }

                    @NonNull
                    /* renamed from: b */
                    public abstract ImmutableList<BinaryImage> mo16033b();

                    @NonNull
                    /* renamed from: c */
                    public abstract Exception mo16032c();

                    @NonNull
                    /* renamed from: d */
                    public abstract Signal mo16031d();

                    @NonNull
                    /* renamed from: e */
                    public abstract ImmutableList<Thread> mo16030e();
                }

                @NonNull
                /* renamed from: a */
                public static Builder m16045a() {
                    return new AutoValue_CrashlyticsReport_Session_Event_Application.Builder();
                }

                @Nullable
                /* renamed from: b */
                public abstract Boolean mo16044b();

                @Nullable
                /* renamed from: c */
                public abstract ImmutableList<CustomAttribute> mo16043c();

                @NonNull
                /* renamed from: d */
                public abstract Execution mo16042d();

                /* renamed from: e */
                public abstract int mo16041e();

                @NonNull
                /* renamed from: f */
                public abstract Builder mo16040f();
            }

            /* loaded from: classes2.dex */
            public static abstract class Builder {
                @NonNull
                /* renamed from: a */
                public abstract Builder mo15971a(long j);

                @NonNull
                /* renamed from: a */
                public abstract Builder mo15970a(@NonNull Application application);

                @NonNull
                /* renamed from: a */
                public abstract Builder mo15969a(@NonNull Device device);

                @NonNull
                /* renamed from: a */
                public abstract Builder mo15968a(@NonNull Log log);

                @NonNull
                /* renamed from: a */
                public abstract Builder mo15967a(@NonNull String str);

                @NonNull
                /* renamed from: a */
                public abstract Event mo15972a();
            }

            /* loaded from: classes2.dex */
            public static abstract class Device {

                /* loaded from: classes2.dex */
                public static abstract class Builder {
                    @NonNull
                    /* renamed from: a */
                    public abstract Builder mo15958a(int i);

                    @NonNull
                    /* renamed from: a */
                    public abstract Builder mo15957a(long j);

                    @NonNull
                    /* renamed from: a */
                    public abstract Builder mo15956a(Double d);

                    @NonNull
                    /* renamed from: a */
                    public abstract Builder mo15955a(boolean z);

                    @NonNull
                    /* renamed from: a */
                    public abstract Device mo15959a();

                    @NonNull
                    /* renamed from: b */
                    public abstract Builder mo15954b(int i);

                    @NonNull
                    /* renamed from: b */
                    public abstract Builder mo15953b(long j);
                }

                @NonNull
                /* renamed from: a */
                public static Builder m15966a() {
                    return new AutoValue_CrashlyticsReport_Session_Event_Device.Builder();
                }

                @Nullable
                /* renamed from: b */
                public abstract Double mo15965b();

                /* renamed from: c */
                public abstract int mo15964c();

                /* renamed from: d */
                public abstract long mo15963d();

                /* renamed from: e */
                public abstract int mo15962e();

                /* renamed from: f */
                public abstract long mo15961f();

                /* renamed from: g */
                public abstract boolean mo15960g();
            }

            /* loaded from: classes2.dex */
            public static abstract class Log {

                /* loaded from: classes2.dex */
                public static abstract class Builder {
                    @NonNull
                    /* renamed from: a */
                    public abstract Builder mo15949a(@NonNull String str);

                    @NonNull
                    /* renamed from: a */
                    public abstract Log mo15950a();
                }

                @NonNull
                /* renamed from: a */
                public static Builder m15952a() {
                    return new AutoValue_CrashlyticsReport_Session_Event_Log.Builder();
                }

                @NonNull
                /* renamed from: b */
                public abstract String mo15951b();
            }

            @NonNull
            /* renamed from: a */
            public static Builder m16052a() {
                return new AutoValue_CrashlyticsReport_Session_Event.Builder();
            }

            @NonNull
            /* renamed from: b */
            public abstract Application mo16051b();

            @NonNull
            /* renamed from: c */
            public abstract Device mo16050c();

            @Nullable
            /* renamed from: d */
            public abstract Log mo16049d();

            /* renamed from: e */
            public abstract long mo16048e();

            @NonNull
            /* renamed from: f */
            public abstract String mo16047f();

            @NonNull
            /* renamed from: g */
            public abstract Builder mo16046g();
        }

        /* loaded from: classes2.dex */
        public static abstract class OperatingSystem {

            /* loaded from: classes2.dex */
            public static abstract class Builder {
                @NonNull
                /* renamed from: a */
                public abstract Builder mo15942a(int i);

                @NonNull
                /* renamed from: a */
                public abstract Builder mo15941a(@NonNull String str);

                @NonNull
                /* renamed from: a */
                public abstract Builder mo15940a(boolean z);

                @NonNull
                /* renamed from: a */
                public abstract OperatingSystem mo15943a();

                @NonNull
                /* renamed from: b */
                public abstract Builder mo15939b(@NonNull String str);
            }

            @NonNull
            /* renamed from: a */
            public static Builder m15948a() {
                return new AutoValue_CrashlyticsReport_Session_OperatingSystem.Builder();
            }

            @NonNull
            /* renamed from: b */
            public abstract String mo15947b();

            /* renamed from: c */
            public abstract int mo15946c();

            @NonNull
            /* renamed from: d */
            public abstract String mo15945d();

            /* renamed from: e */
            public abstract boolean mo15944e();
        }

        /* loaded from: classes2.dex */
        public static abstract class User {

            /* loaded from: classes2.dex */
            public static abstract class Builder {
                @NonNull
                /* renamed from: a */
                public abstract Builder mo15935a(@NonNull String str);

                @NonNull
                /* renamed from: a */
                public abstract User mo15936a();
            }

            @NonNull
            /* renamed from: a */
            public static Builder m15938a() {
                return new AutoValue_CrashlyticsReport_Session_User.Builder();
            }

            @NonNull
            /* renamed from: b */
            public abstract String mo15937b();
        }

        @NonNull
        /* renamed from: a */
        public static Builder m16113a() {
            return new AutoValue_CrashlyticsReport_Session.Builder().mo16075a(false);
        }

        @NonNull
        /* renamed from: b */
        public abstract Application mo16110b();

        @Nullable
        /* renamed from: c */
        public abstract Device mo16109c();

        @Nullable
        /* renamed from: d */
        public abstract Long mo16108d();

        @Nullable
        /* renamed from: e */
        public abstract ImmutableList<Event> mo16107e();

        @NonNull
        /* renamed from: f */
        public abstract String mo16106f();

        /* renamed from: g */
        public abstract int mo16105g();

        @NonNull
        @Encodable.Ignore
        /* renamed from: h */
        public abstract String mo16104h();

        @NonNull
        /* renamed from: i */
        public byte[] m16103i() {
            return mo16104h().getBytes(CrashlyticsReport.f27276a);
        }

        @Nullable
        /* renamed from: j */
        public abstract OperatingSystem mo16102j();

        /* renamed from: k */
        public abstract long mo16101k();

        @Nullable
        /* renamed from: l */
        public abstract User mo16100l();

        /* renamed from: m */
        public abstract boolean mo16099m();

        @NonNull
        /* renamed from: n */
        public abstract Builder mo16098n();

        @NonNull
        /* renamed from: a */
        public Session m16111a(@NonNull ImmutableList<Event> immutableList) {
            return mo16098n().mo16078a(immutableList).mo16085a();
        }

        @NonNull
        /* renamed from: a */
        public Session m16112a(long j, boolean z, @Nullable String str) {
            Builder n = mo16098n();
            n.mo16077a(Long.valueOf(j));
            n.mo16075a(z);
            if (str != null) {
                n.mo16079a(User.m15938a().mo15935a(str).mo15936a()).mo16085a();
            }
            return n.mo16085a();
        }
    }

    /* loaded from: classes2.dex */
    public enum Type {
        INCOMPLETE,
        JAVA,
        NATIVE
    }

    @NonNull
    /* renamed from: b */
    public static Builder m16151b() {
        return new AutoValue_CrashlyticsReport.Builder();
    }

    @NonNull
    /* renamed from: c */
    public abstract String mo16150c();

    @NonNull
    /* renamed from: d */
    public abstract String mo16149d();

    @NonNull
    /* renamed from: e */
    public abstract String mo16148e();

    @NonNull
    /* renamed from: f */
    public abstract String mo16147f();

    @Nullable
    /* renamed from: g */
    public abstract FilesPayload mo16146g();

    /* renamed from: h */
    public abstract int mo16145h();

    @NonNull
    /* renamed from: i */
    public abstract String mo16144i();

    @Nullable
    /* renamed from: j */
    public abstract Session mo16143j();

    @Encodable.Ignore
    /* renamed from: k */
    public Type m16142k() {
        if (mo16143j() != null) {
            return Type.JAVA;
        }
        if (mo16146g() != null) {
            return Type.NATIVE;
        }
        return Type.INCOMPLETE;
    }

    @NonNull
    /* renamed from: l */
    public abstract Builder mo16141l();

    @NonNull
    /* renamed from: a */
    public CrashlyticsReport m16152a(@NonNull ImmutableList<Session.Event> immutableList) {
        if (mo16143j() != null) {
            return mo16141l().mo16137a(mo16143j().m16111a(immutableList)).mo16140a();
        }
        throw new IllegalStateException("Reports without sessions cannot have events added to them.");
    }

    @NonNull
    /* renamed from: a */
    public CrashlyticsReport m16153a(@NonNull FilesPayload filesPayload) {
        return mo16141l().mo16137a((Session) null).mo16138a(filesPayload).mo16140a();
    }

    @NonNull
    /* renamed from: a */
    public CrashlyticsReport m16154a(long j, boolean z, @Nullable String str) {
        Builder l = mo16141l();
        if (mo16143j() != null) {
            l.mo16137a(mo16143j().m16112a(j, z, str));
        }
        return l.mo16140a();
    }
}
