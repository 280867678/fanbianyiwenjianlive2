package com.google.firebase.crashlytics.internal.model;

import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import com.google.firebase.encoders.config.Configurator;
import com.google.firebase.encoders.config.EncoderConfig;
import com.lody.virtual.client.ipc.ServiceManagerNative;
import com.lody.virtual.server.p371pm.VUserManagerService;
import com.tencent.smtt.sdk.TbsVideoCacheTask;
import java.io.IOException;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* loaded from: classes2.dex */
public final class AutoCrashlyticsReportEncoder implements Configurator {

    /* renamed from: a */
    public static final Configurator f27086a = new AutoCrashlyticsReportEncoder();

    /* loaded from: classes2.dex */
    private static final class CrashlyticsReportCustomAttributeEncoder implements ObjectEncoder<CrashlyticsReport.CustomAttribute> {

        /* renamed from: a */
        public static final CrashlyticsReportCustomAttributeEncoder f27087a = new CrashlyticsReportCustomAttributeEncoder();

        /* renamed from: a */
        public void mo15633a(CrashlyticsReport.CustomAttribute customAttribute, ObjectEncoderContext objectEncoderContext) throws IOException {
            objectEncoderContext.mo15622a("key", customAttribute.mo16130b());
            objectEncoderContext.mo15622a("value", customAttribute.mo16129c());
        }
    }

    /* loaded from: classes2.dex */
    private static final class CrashlyticsReportEncoder implements ObjectEncoder<CrashlyticsReport> {

        /* renamed from: a */
        public static final CrashlyticsReportEncoder f27088a = new CrashlyticsReportEncoder();

        /* renamed from: a */
        public void mo15633a(CrashlyticsReport crashlyticsReport, ObjectEncoderContext objectEncoderContext) throws IOException {
            objectEncoderContext.mo15622a("sdkVersion", crashlyticsReport.mo16144i());
            objectEncoderContext.mo15622a("gmpAppId", crashlyticsReport.mo16148e());
            objectEncoderContext.mo15624a("platform", crashlyticsReport.mo16145h());
            objectEncoderContext.mo15622a("installationUuid", crashlyticsReport.mo16147f());
            objectEncoderContext.mo15622a("buildVersion", crashlyticsReport.mo16150c());
            objectEncoderContext.mo15622a("displayVersion", crashlyticsReport.mo16149d());
            objectEncoderContext.mo15622a("session", crashlyticsReport.mo16143j());
            objectEncoderContext.mo15622a("ndkPayload", crashlyticsReport.mo16146g());
        }
    }

    /* loaded from: classes2.dex */
    private static final class CrashlyticsReportFilesPayloadEncoder implements ObjectEncoder<CrashlyticsReport.FilesPayload> {

        /* renamed from: a */
        public static final CrashlyticsReportFilesPayloadEncoder f27089a = new CrashlyticsReportFilesPayloadEncoder();

        /* renamed from: a */
        public void mo15633a(CrashlyticsReport.FilesPayload filesPayload, ObjectEncoderContext objectEncoderContext) throws IOException {
            objectEncoderContext.mo15622a("files", filesPayload.mo16124b());
            objectEncoderContext.mo15622a("orgId", filesPayload.mo16123c());
        }
    }

    /* loaded from: classes2.dex */
    private static final class CrashlyticsReportFilesPayloadFileEncoder implements ObjectEncoder<CrashlyticsReport.FilesPayload.File> {

        /* renamed from: a */
        public static final CrashlyticsReportFilesPayloadFileEncoder f27090a = new CrashlyticsReportFilesPayloadFileEncoder();

        /* renamed from: a */
        public void mo15633a(CrashlyticsReport.FilesPayload.File file, ObjectEncoderContext objectEncoderContext) throws IOException {
            objectEncoderContext.mo15622a(TbsVideoCacheTask.KEY_VIDEO_CACHE_PARAM_FILENAME, file.mo16117c());
            objectEncoderContext.mo15622a("contents", file.mo16118b());
        }
    }

    /* loaded from: classes2.dex */
    private static final class CrashlyticsReportSessionApplicationEncoder implements ObjectEncoder<CrashlyticsReport.Session.Application> {

        /* renamed from: a */
        public static final CrashlyticsReportSessionApplicationEncoder f27091a = new CrashlyticsReportSessionApplicationEncoder();

        /* renamed from: a */
        public void mo15633a(CrashlyticsReport.Session.Application application, ObjectEncoderContext objectEncoderContext) throws IOException {
            objectEncoderContext.mo15622a("identifier", application.mo16095c());
            objectEncoderContext.mo15622a(VUserManagerService.ATTR_USER_VERSION, application.mo16092f());
            objectEncoderContext.mo15622a("displayVersion", application.mo16096b());
            objectEncoderContext.mo15622a("organization", application.mo16093e());
            objectEncoderContext.mo15622a("installationUuid", application.mo16094d());
        }
    }

    /* loaded from: classes2.dex */
    private static final class CrashlyticsReportSessionApplicationOrganizationEncoder implements ObjectEncoder<CrashlyticsReport.Session.Application.Organization> {

        /* renamed from: a */
        public static final CrashlyticsReportSessionApplicationOrganizationEncoder f27092a = new CrashlyticsReportSessionApplicationOrganizationEncoder();

        /* renamed from: a */
        public void mo15633a(CrashlyticsReport.Session.Application.Organization organization, ObjectEncoderContext objectEncoderContext) throws IOException {
            objectEncoderContext.mo15622a("clsId", organization.mo16086a());
        }
    }

    /* loaded from: classes2.dex */
    private static final class CrashlyticsReportSessionDeviceEncoder implements ObjectEncoder<CrashlyticsReport.Session.Device> {

        /* renamed from: a */
        public static final CrashlyticsReportSessionDeviceEncoder f27093a = new CrashlyticsReportSessionDeviceEncoder();

        /* renamed from: a */
        public void mo15633a(CrashlyticsReport.Session.Device device, ObjectEncoderContext objectEncoderContext) throws IOException {
            objectEncoderContext.mo15624a("arch", device.mo16071b());
            objectEncoderContext.mo15622a("model", device.mo16067f());
            objectEncoderContext.mo15624a("cores", device.mo16070c());
            objectEncoderContext.mo15623a("ram", device.mo16065h());
            objectEncoderContext.mo15623a("diskSpace", device.mo16069d());
            objectEncoderContext.mo15621a("simulator", device.mo16063j());
            objectEncoderContext.mo15624a("state", device.mo16064i());
            objectEncoderContext.mo15622a("manufacturer", device.mo16068e());
            objectEncoderContext.mo15622a("modelClass", device.mo16066g());
        }
    }

    /* loaded from: classes2.dex */
    private static final class CrashlyticsReportSessionEncoder implements ObjectEncoder<CrashlyticsReport.Session> {

        /* renamed from: a */
        public static final CrashlyticsReportSessionEncoder f27094a = new CrashlyticsReportSessionEncoder();

        /* renamed from: a */
        public void mo15633a(CrashlyticsReport.Session session, ObjectEncoderContext objectEncoderContext) throws IOException {
            objectEncoderContext.mo15622a("generator", session.mo16106f());
            objectEncoderContext.mo15622a("identifier", session.m16103i());
            objectEncoderContext.mo15623a("startedAt", session.mo16101k());
            objectEncoderContext.mo15622a("endedAt", session.mo16108d());
            objectEncoderContext.mo15621a("crashed", session.mo16099m());
            objectEncoderContext.mo15622a(ServiceManagerNative.APP, session.mo16110b());
            objectEncoderContext.mo15622a("user", session.mo16100l());
            objectEncoderContext.mo15622a("os", session.mo16102j());
            objectEncoderContext.mo15622a(ServiceManagerNative.DEVICE, session.mo16109c());
            objectEncoderContext.mo15622a("events", session.mo16107e());
            objectEncoderContext.mo15624a("generatorType", session.mo16105g());
        }
    }

    /* loaded from: classes2.dex */
    private static final class CrashlyticsReportSessionEventApplicationEncoder implements ObjectEncoder<CrashlyticsReport.Session.Event.Application> {

        /* renamed from: a */
        public static final CrashlyticsReportSessionEventApplicationEncoder f27095a = new CrashlyticsReportSessionEventApplicationEncoder();

        /* renamed from: a */
        public void mo15633a(CrashlyticsReport.Session.Event.Application application, ObjectEncoderContext objectEncoderContext) throws IOException {
            objectEncoderContext.mo15622a("execution", application.mo16042d());
            objectEncoderContext.mo15622a("customAttributes", application.mo16043c());
            objectEncoderContext.mo15622a("background", application.mo16044b());
            objectEncoderContext.mo15624a("uiOrientation", application.mo16041e());
        }
    }

    /* renamed from: com.google.firebase.crashlytics.internal.model.AutoCrashlyticsReportEncoder$CrashlyticsReportSessionEventApplicationExecutionBinaryImageEncoder */
    /* loaded from: classes2.dex */
    private static final class C4023x99c932db implements ObjectEncoder<CrashlyticsReport.Session.Event.Application.Execution.BinaryImage> {

        /* renamed from: a */
        public static final C4023x99c932db f27096a = new C4023x99c932db();

        /* renamed from: a */
        public void mo15633a(CrashlyticsReport.Session.Event.Application.Execution.BinaryImage binaryImage, ObjectEncoderContext objectEncoderContext) throws IOException {
            objectEncoderContext.mo15623a("baseAddress", binaryImage.mo16028b());
            objectEncoderContext.mo15623a("size", binaryImage.mo16026d());
            objectEncoderContext.mo15622a(VUserManagerService.TAG_NAME, binaryImage.mo16027c());
            objectEncoderContext.mo15622a("uuid", binaryImage.m16024f());
        }
    }

    /* loaded from: classes2.dex */
    private static final class CrashlyticsReportSessionEventApplicationExecutionEncoder implements ObjectEncoder<CrashlyticsReport.Session.Event.Application.Execution> {

        /* renamed from: a */
        public static final CrashlyticsReportSessionEventApplicationExecutionEncoder f27097a = new CrashlyticsReportSessionEventApplicationExecutionEncoder();

        /* renamed from: a */
        public void mo15633a(CrashlyticsReport.Session.Event.Application.Execution execution, ObjectEncoderContext objectEncoderContext) throws IOException {
            objectEncoderContext.mo15622a("threads", execution.mo16030e());
            objectEncoderContext.mo15622a("exception", execution.mo16032c());
            objectEncoderContext.mo15622a("signal", execution.mo16031d());
            objectEncoderContext.mo15622a("binaries", execution.mo16033b());
        }
    }

    /* renamed from: com.google.firebase.crashlytics.internal.model.AutoCrashlyticsReportEncoder$CrashlyticsReportSessionEventApplicationExecutionExceptionEncoder */
    /* loaded from: classes2.dex */
    private static final class C4024x55689506 implements ObjectEncoder<CrashlyticsReport.Session.Event.Application.Execution.Exception> {

        /* renamed from: a */
        public static final C4024x55689506 f27098a = new C4024x55689506();

        /* renamed from: a */
        public void mo15633a(CrashlyticsReport.Session.Event.Application.Execution.Exception exception, ObjectEncoderContext objectEncoderContext) throws IOException {
            objectEncoderContext.mo15622a("type", exception.mo16007f());
            objectEncoderContext.mo15622a("reason", exception.mo16008e());
            objectEncoderContext.mo15622a("frames", exception.mo16010c());
            objectEncoderContext.mo15622a("causedBy", exception.mo16011b());
            objectEncoderContext.mo15624a("overflowCount", exception.mo16009d());
        }
    }

    /* loaded from: classes2.dex */
    private static final class CrashlyticsReportSessionEventApplicationExecutionSignalEncoder implements ObjectEncoder<CrashlyticsReport.Session.Event.Application.Execution.Signal> {

        /* renamed from: a */
        public static final CrashlyticsReportSessionEventApplicationExecutionSignalEncoder f27099a = new CrashlyticsReportSessionEventApplicationExecutionSignalEncoder();

        /* renamed from: a */
        public void mo15633a(CrashlyticsReport.Session.Event.Application.Execution.Signal signal, ObjectEncoderContext objectEncoderContext) throws IOException {
            objectEncoderContext.mo15622a(VUserManagerService.TAG_NAME, signal.mo15997d());
            objectEncoderContext.mo15622a("code", signal.mo15998c());
            objectEncoderContext.mo15623a("address", signal.mo15999b());
        }
    }

    /* loaded from: classes2.dex */
    private static final class CrashlyticsReportSessionEventApplicationExecutionThreadEncoder implements ObjectEncoder<CrashlyticsReport.Session.Event.Application.Execution.Thread> {

        /* renamed from: a */
        public static final CrashlyticsReportSessionEventApplicationExecutionThreadEncoder f27100a = new CrashlyticsReportSessionEventApplicationExecutionThreadEncoder();

        /* renamed from: a */
        public void mo15633a(CrashlyticsReport.Session.Event.Application.Execution.Thread thread, ObjectEncoderContext objectEncoderContext) throws IOException {
            objectEncoderContext.mo15622a(VUserManagerService.TAG_NAME, thread.mo15989d());
            objectEncoderContext.mo15624a("importance", thread.mo15990c());
            objectEncoderContext.mo15622a("frames", thread.mo15991b());
        }
    }

    /* renamed from: com.google.firebase.crashlytics.internal.model.AutoCrashlyticsReportEncoder$CrashlyticsReportSessionEventApplicationExecutionThreadFrameEncoder */
    /* loaded from: classes2.dex */
    private static final class C4025xc3999712 implements ObjectEncoder<CrashlyticsReport.Session.Event.Application.Execution.Thread.Frame> {

        /* renamed from: a */
        public static final C4025xc3999712 f27101a = new C4025xc3999712();

        /* renamed from: a */
        public void mo15633a(CrashlyticsReport.Session.Event.Application.Execution.Thread.Frame frame, ObjectEncoderContext objectEncoderContext) throws IOException {
            objectEncoderContext.mo15623a("pc", frame.mo15980e());
            objectEncoderContext.mo15622a("symbol", frame.mo15979f());
            objectEncoderContext.mo15622a("file", frame.mo15983b());
            objectEncoderContext.mo15623a(IjkMediaPlayer.OnNativeInvokeListener.ARG_OFFSET, frame.mo15981d());
            objectEncoderContext.mo15624a("importance", frame.mo15982c());
        }
    }

    /* loaded from: classes2.dex */
    private static final class CrashlyticsReportSessionEventDeviceEncoder implements ObjectEncoder<CrashlyticsReport.Session.Event.Device> {

        /* renamed from: a */
        public static final CrashlyticsReportSessionEventDeviceEncoder f27102a = new CrashlyticsReportSessionEventDeviceEncoder();

        /* renamed from: a */
        public void mo15633a(CrashlyticsReport.Session.Event.Device device, ObjectEncoderContext objectEncoderContext) throws IOException {
            objectEncoderContext.mo15622a("batteryLevel", device.mo15965b());
            objectEncoderContext.mo15624a("batteryVelocity", device.mo15964c());
            objectEncoderContext.mo15621a("proximityOn", device.mo15960g());
            objectEncoderContext.mo15624a("orientation", device.mo15962e());
            objectEncoderContext.mo15623a("ramUsed", device.mo15961f());
            objectEncoderContext.mo15623a("diskUsed", device.mo15963d());
        }
    }

    /* loaded from: classes2.dex */
    private static final class CrashlyticsReportSessionEventEncoder implements ObjectEncoder<CrashlyticsReport.Session.Event> {

        /* renamed from: a */
        public static final CrashlyticsReportSessionEventEncoder f27103a = new CrashlyticsReportSessionEventEncoder();

        /* renamed from: a */
        public void mo15633a(CrashlyticsReport.Session.Event event, ObjectEncoderContext objectEncoderContext) throws IOException {
            objectEncoderContext.mo15623a("timestamp", event.mo16048e());
            objectEncoderContext.mo15622a("type", event.mo16047f());
            objectEncoderContext.mo15622a(ServiceManagerNative.APP, event.mo16051b());
            objectEncoderContext.mo15622a(ServiceManagerNative.DEVICE, event.mo16050c());
            objectEncoderContext.mo15622a("log", event.mo16049d());
        }
    }

    /* loaded from: classes2.dex */
    private static final class CrashlyticsReportSessionEventLogEncoder implements ObjectEncoder<CrashlyticsReport.Session.Event.Log> {

        /* renamed from: a */
        public static final CrashlyticsReportSessionEventLogEncoder f27104a = new CrashlyticsReportSessionEventLogEncoder();

        /* renamed from: a */
        public void mo15633a(CrashlyticsReport.Session.Event.Log log, ObjectEncoderContext objectEncoderContext) throws IOException {
            objectEncoderContext.mo15622a("content", log.mo15951b());
        }
    }

    /* loaded from: classes2.dex */
    private static final class CrashlyticsReportSessionOperatingSystemEncoder implements ObjectEncoder<CrashlyticsReport.Session.OperatingSystem> {

        /* renamed from: a */
        public static final CrashlyticsReportSessionOperatingSystemEncoder f27105a = new CrashlyticsReportSessionOperatingSystemEncoder();

        /* renamed from: a */
        public void mo15633a(CrashlyticsReport.Session.OperatingSystem operatingSystem, ObjectEncoderContext objectEncoderContext) throws IOException {
            objectEncoderContext.mo15624a("platform", operatingSystem.mo15946c());
            objectEncoderContext.mo15622a(VUserManagerService.ATTR_USER_VERSION, operatingSystem.mo15945d());
            objectEncoderContext.mo15622a("buildVersion", operatingSystem.mo15947b());
            objectEncoderContext.mo15621a("jailbroken", operatingSystem.mo15944e());
        }
    }

    /* loaded from: classes2.dex */
    private static final class CrashlyticsReportSessionUserEncoder implements ObjectEncoder<CrashlyticsReport.Session.User> {

        /* renamed from: a */
        public static final CrashlyticsReportSessionUserEncoder f27106a = new CrashlyticsReportSessionUserEncoder();

        /* renamed from: a */
        public void mo15633a(CrashlyticsReport.Session.User user, ObjectEncoderContext objectEncoderContext) throws IOException {
            objectEncoderContext.mo15622a("identifier", user.mo15937b());
        }
    }

    @Override // com.google.firebase.encoders.config.Configurator
    /* renamed from: a */
    public void mo15651a(EncoderConfig<?> encoderConfig) {
        encoderConfig.mo15646a(CrashlyticsReport.class, CrashlyticsReportEncoder.f27088a);
        encoderConfig.mo15646a(AutoValue_CrashlyticsReport.class, CrashlyticsReportEncoder.f27088a);
        encoderConfig.mo15646a(CrashlyticsReport.Session.class, CrashlyticsReportSessionEncoder.f27094a);
        encoderConfig.mo15646a(AutoValue_CrashlyticsReport_Session.class, CrashlyticsReportSessionEncoder.f27094a);
        encoderConfig.mo15646a(CrashlyticsReport.Session.Application.class, CrashlyticsReportSessionApplicationEncoder.f27091a);
        encoderConfig.mo15646a(AutoValue_CrashlyticsReport_Session_Application.class, CrashlyticsReportSessionApplicationEncoder.f27091a);
        encoderConfig.mo15646a(CrashlyticsReport.Session.Application.Organization.class, CrashlyticsReportSessionApplicationOrganizationEncoder.f27092a);
        encoderConfig.mo15646a(AutoValue_CrashlyticsReport_Session_Application_Organization.class, CrashlyticsReportSessionApplicationOrganizationEncoder.f27092a);
        encoderConfig.mo15646a(CrashlyticsReport.Session.User.class, CrashlyticsReportSessionUserEncoder.f27106a);
        encoderConfig.mo15646a(AutoValue_CrashlyticsReport_Session_User.class, CrashlyticsReportSessionUserEncoder.f27106a);
        encoderConfig.mo15646a(CrashlyticsReport.Session.OperatingSystem.class, CrashlyticsReportSessionOperatingSystemEncoder.f27105a);
        encoderConfig.mo15646a(AutoValue_CrashlyticsReport_Session_OperatingSystem.class, CrashlyticsReportSessionOperatingSystemEncoder.f27105a);
        encoderConfig.mo15646a(CrashlyticsReport.Session.Device.class, CrashlyticsReportSessionDeviceEncoder.f27093a);
        encoderConfig.mo15646a(AutoValue_CrashlyticsReport_Session_Device.class, CrashlyticsReportSessionDeviceEncoder.f27093a);
        encoderConfig.mo15646a(CrashlyticsReport.Session.Event.class, CrashlyticsReportSessionEventEncoder.f27103a);
        encoderConfig.mo15646a(AutoValue_CrashlyticsReport_Session_Event.class, CrashlyticsReportSessionEventEncoder.f27103a);
        encoderConfig.mo15646a(CrashlyticsReport.Session.Event.Application.class, CrashlyticsReportSessionEventApplicationEncoder.f27095a);
        encoderConfig.mo15646a(AutoValue_CrashlyticsReport_Session_Event_Application.class, CrashlyticsReportSessionEventApplicationEncoder.f27095a);
        encoderConfig.mo15646a(CrashlyticsReport.Session.Event.Application.Execution.class, CrashlyticsReportSessionEventApplicationExecutionEncoder.f27097a);
        encoderConfig.mo15646a(AutoValue_CrashlyticsReport_Session_Event_Application_Execution.class, CrashlyticsReportSessionEventApplicationExecutionEncoder.f27097a);
        encoderConfig.mo15646a(CrashlyticsReport.Session.Event.Application.Execution.Thread.class, CrashlyticsReportSessionEventApplicationExecutionThreadEncoder.f27100a);
        encoderConfig.mo15646a(C4043x7e3e3ebd.class, CrashlyticsReportSessionEventApplicationExecutionThreadEncoder.f27100a);
        encoderConfig.mo15646a(CrashlyticsReport.Session.Event.Application.Execution.Thread.Frame.class, C4025xc3999712.f27101a);
        encoderConfig.mo15646a(C4045xce3d994b.class, C4025xc3999712.f27101a);
        encoderConfig.mo15646a(CrashlyticsReport.Session.Event.Application.Execution.Exception.class, C4024x55689506.f27098a);
        encoderConfig.mo15646a(C4039xc2f5febc.class, C4024x55689506.f27098a);
        encoderConfig.mo15646a(CrashlyticsReport.Session.Event.Application.Execution.Signal.class, CrashlyticsReportSessionEventApplicationExecutionSignalEncoder.f27099a);
        encoderConfig.mo15646a(C4041x7c929f5b.class, CrashlyticsReportSessionEventApplicationExecutionSignalEncoder.f27099a);
        encoderConfig.mo15646a(CrashlyticsReport.Session.Event.Application.Execution.BinaryImage.class, C4023x99c932db.f27096a);
        encoderConfig.mo15646a(C4037xfe724d07.class, C4023x99c932db.f27096a);
        encoderConfig.mo15646a(CrashlyticsReport.CustomAttribute.class, CrashlyticsReportCustomAttributeEncoder.f27087a);
        encoderConfig.mo15646a(AutoValue_CrashlyticsReport_CustomAttribute.class, CrashlyticsReportCustomAttributeEncoder.f27087a);
        encoderConfig.mo15646a(CrashlyticsReport.Session.Event.Device.class, CrashlyticsReportSessionEventDeviceEncoder.f27102a);
        encoderConfig.mo15646a(AutoValue_CrashlyticsReport_Session_Event_Device.class, CrashlyticsReportSessionEventDeviceEncoder.f27102a);
        encoderConfig.mo15646a(CrashlyticsReport.Session.Event.Log.class, CrashlyticsReportSessionEventLogEncoder.f27104a);
        encoderConfig.mo15646a(AutoValue_CrashlyticsReport_Session_Event_Log.class, CrashlyticsReportSessionEventLogEncoder.f27104a);
        encoderConfig.mo15646a(CrashlyticsReport.FilesPayload.class, CrashlyticsReportFilesPayloadEncoder.f27089a);
        encoderConfig.mo15646a(AutoValue_CrashlyticsReport_FilesPayload.class, CrashlyticsReportFilesPayloadEncoder.f27089a);
        encoderConfig.mo15646a(CrashlyticsReport.FilesPayload.File.class, CrashlyticsReportFilesPayloadFileEncoder.f27090a);
        encoderConfig.mo15646a(AutoValue_CrashlyticsReport_FilesPayload_File.class, CrashlyticsReportFilesPayloadFileEncoder.f27090a);
    }
}
