package com.dlna.upnp.control;

import android.util.Log;
import androidx.annotation.Nullable;
import com.dlna.upnp.control.callback.ControlCallback;
import com.dlna.upnp.control.callback.ControlReceiveCallback;
import com.dlna.upnp.entity.ClingPositionResponse;
import com.dlna.upnp.entity.ClingResponse;
import com.dlna.upnp.entity.ClingVolumeResponse;
import com.dlna.upnp.entity.IResponse;
import com.dlna.upnp.service.manager.ClingManager;
import com.dlna.upnp.util.ClingUtils;
import com.dlna.upnp.util.Utils;
import java.text.SimpleDateFormat;
import java.util.Date;
import org.fourthline.cling.controlpoint.ControlPoint;
import org.fourthline.cling.model.action.ActionInvocation;
import org.fourthline.cling.model.message.UpnpResponse;
import org.fourthline.cling.model.meta.Service;
import org.fourthline.cling.support.avtransport.callback.GetPositionInfo;
import org.fourthline.cling.support.avtransport.callback.Pause;
import org.fourthline.cling.support.avtransport.callback.Play;
import org.fourthline.cling.support.avtransport.callback.Seek;
import org.fourthline.cling.support.avtransport.callback.SetAVTransportURI;
import org.fourthline.cling.support.avtransport.callback.Stop;
import org.fourthline.cling.support.model.DIDLObject;
import org.fourthline.cling.support.model.PositionInfo;
import org.fourthline.cling.support.model.ProtocolInfo;
import org.fourthline.cling.support.model.Res;
import org.fourthline.cling.support.model.item.VideoItem;
import org.fourthline.cling.support.renderingcontrol.callback.GetVolume;
import org.fourthline.cling.support.renderingcontrol.callback.SetMute;
import org.fourthline.cling.support.renderingcontrol.callback.SetVolume;
import org.seamless.util.MimeType;

/* loaded from: classes6.dex */
public class ClingPlayControl implements IPlayControl {
    private static final String DIDL_LITE_FOOTER = "</DIDL-Lite>";
    private static final String DIDL_LITE_HEADER = "<?xml version=\"1.0\"?><DIDL-Lite xmlns=\"urn:schemas-upnp-org:metadata-1-0/DIDL-Lite/\" xmlns:dc=\"http://purl.org/dc/elements/1.1/\" xmlns:upnp=\"urn:schemas-upnp-org:metadata-1-0/upnp/\" xmlns:dlna=\"urn:schemas-dlna-org:metadata-1-0/\">";
    private static final int RECEIVE_DELAY = 0;
    private static final String TAG = "ClingPlayControl";
    private long mVolumeLastTime = 0;
    private int mCurrentState = 3;

    @Override // com.dlna.upnp.control.IPlayControl
    public void playNew(final String str, final String str2, final String str3, final String str4, final ControlCallback controlCallback) {
        stop(new ControlCallback() { // from class: com.dlna.upnp.control.ClingPlayControl.1
            @Override // com.dlna.upnp.control.callback.ControlCallback
            public void success(IResponse iResponse) {
                ClingPlayControl.this.setAVTransportURI(str, str2, str3, str4, new ControlCallback() { // from class: com.dlna.upnp.control.ClingPlayControl.1.1
                    @Override // com.dlna.upnp.control.callback.ControlCallback
                    public void success(IResponse iResponse2) {
                        AnonymousClass1 r2 = AnonymousClass1.this;
                        ClingPlayControl.this.play(controlCallback);
                    }

                    @Override // com.dlna.upnp.control.callback.ControlCallback
                    public void fail(IResponse iResponse2) {
                        if (Utils.isNotNull(controlCallback)) {
                            controlCallback.fail(iResponse2);
                        }
                    }
                });
            }

            @Override // com.dlna.upnp.control.callback.ControlCallback
            public void fail(IResponse iResponse) {
                if (Utils.isNotNull(controlCallback)) {
                    controlCallback.fail(iResponse);
                }
            }
        });
    }

    @Override // com.dlna.upnp.control.IPlayControl
    public void playNew(String str, String str2, @Nullable final ControlCallback controlCallback) {
        setAVTransportURI(str, str2, new ControlCallback() { // from class: com.dlna.upnp.control.ClingPlayControl.2
            @Override // com.dlna.upnp.control.callback.ControlCallback
            public void success(IResponse iResponse) {
                ClingPlayControl.this.play(controlCallback);
            }

            @Override // com.dlna.upnp.control.callback.ControlCallback
            public void fail(IResponse iResponse) {
                if (Utils.isNotNull(controlCallback)) {
                    controlCallback.fail(iResponse);
                }
            }
        });
    }

    @Override // com.dlna.upnp.control.IPlayControl
    public void play(final ControlCallback controlCallback) {
        Service findServiceFromSelectedDevice = ClingUtils.findServiceFromSelectedDevice(ClingManager.AV_TRANSPORT_SERVICE);
        if (!Utils.isNull(findServiceFromSelectedDevice)) {
            ControlPoint controlPoint = ClingUtils.getControlPoint();
            if (!Utils.isNull(controlPoint)) {
                controlPoint.execute(new Play(findServiceFromSelectedDevice) { // from class: com.dlna.upnp.control.ClingPlayControl.3
                    @Override // org.fourthline.cling.support.avtransport.callback.Play, org.fourthline.cling.controlpoint.ActionCallback
                    public void success(ActionInvocation actionInvocation) {
                        super.success(actionInvocation);
                        if (Utils.isNotNull(controlCallback)) {
                            controlCallback.success(new ClingResponse(actionInvocation));
                        }
                    }

                    @Override // org.fourthline.cling.controlpoint.ActionCallback
                    public void failure(ActionInvocation actionInvocation, UpnpResponse upnpResponse, String str) {
                        if (Utils.isNotNull(controlCallback)) {
                            controlCallback.fail(new ClingResponse(actionInvocation, upnpResponse, str));
                        }
                    }
                });
            }
        }
    }

    @Override // com.dlna.upnp.control.IPlayControl
    public void pause(final ControlCallback controlCallback) {
        Service findServiceFromSelectedDevice = ClingUtils.findServiceFromSelectedDevice(ClingManager.AV_TRANSPORT_SERVICE);
        if (!Utils.isNull(findServiceFromSelectedDevice)) {
            ControlPoint controlPoint = ClingUtils.getControlPoint();
            if (!Utils.isNull(controlPoint)) {
                controlPoint.execute(new Pause(findServiceFromSelectedDevice) { // from class: com.dlna.upnp.control.ClingPlayControl.4
                    @Override // org.fourthline.cling.support.avtransport.callback.Pause, org.fourthline.cling.controlpoint.ActionCallback
                    public void success(ActionInvocation actionInvocation) {
                        super.success(actionInvocation);
                        if (Utils.isNotNull(controlCallback)) {
                            controlCallback.success(new ClingResponse(actionInvocation));
                        }
                    }

                    @Override // org.fourthline.cling.controlpoint.ActionCallback
                    public void failure(ActionInvocation actionInvocation, UpnpResponse upnpResponse, String str) {
                        if (Utils.isNotNull(controlCallback)) {
                            controlCallback.fail(new ClingResponse(actionInvocation, upnpResponse, str));
                        }
                    }
                });
            }
        }
    }

    @Override // com.dlna.upnp.control.IPlayControl
    public void stop(final ControlCallback controlCallback) {
        Service findServiceFromSelectedDevice = ClingUtils.findServiceFromSelectedDevice(ClingManager.AV_TRANSPORT_SERVICE);
        if (!Utils.isNull(findServiceFromSelectedDevice)) {
            ControlPoint controlPoint = ClingUtils.getControlPoint();
            if (!Utils.isNull(controlPoint)) {
                controlPoint.execute(new Stop(findServiceFromSelectedDevice) { // from class: com.dlna.upnp.control.ClingPlayControl.5
                    @Override // org.fourthline.cling.support.avtransport.callback.Stop, org.fourthline.cling.controlpoint.ActionCallback
                    public void success(ActionInvocation actionInvocation) {
                        super.success(actionInvocation);
                        if (Utils.isNotNull(controlCallback)) {
                            controlCallback.success(new ClingResponse(actionInvocation));
                        }
                    }

                    @Override // org.fourthline.cling.controlpoint.ActionCallback
                    public void failure(ActionInvocation actionInvocation, UpnpResponse upnpResponse, String str) {
                        if (Utils.isNotNull(controlCallback)) {
                            controlCallback.fail(new ClingResponse(actionInvocation, upnpResponse, str));
                        }
                    }
                });
            }
        }
    }

    @Override // com.dlna.upnp.control.IPlayControl
    public void seek(int i, final ControlCallback controlCallback) {
        Service findServiceFromSelectedDevice = ClingUtils.findServiceFromSelectedDevice(ClingManager.AV_TRANSPORT_SERVICE);
        if (!Utils.isNull(findServiceFromSelectedDevice)) {
            ControlPoint controlPoint = ClingUtils.getControlPoint();
            if (!Utils.isNull(controlPoint)) {
                String stringTime = Utils.getStringTime(i);
                String str = TAG;
                Log.e(str, "seek->pos: " + i + ", time: " + stringTime);
                controlPoint.execute(new Seek(findServiceFromSelectedDevice, stringTime) { // from class: com.dlna.upnp.control.ClingPlayControl.6
                    @Override // org.fourthline.cling.support.avtransport.callback.Seek, org.fourthline.cling.controlpoint.ActionCallback
                    public void success(ActionInvocation actionInvocation) {
                        super.success(actionInvocation);
                        if (Utils.isNotNull(controlCallback)) {
                            controlCallback.success(new ClingResponse(actionInvocation));
                        }
                    }

                    @Override // org.fourthline.cling.controlpoint.ActionCallback
                    public void failure(ActionInvocation actionInvocation, UpnpResponse upnpResponse, String str2) {
                        if (Utils.isNotNull(controlCallback)) {
                            controlCallback.fail(new ClingResponse(actionInvocation, upnpResponse, str2));
                        }
                    }
                });
            }
        }
    }

    @Override // com.dlna.upnp.control.IPlayControl
    public void setVolume(int i, @Nullable final ControlCallback controlCallback) {
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis > this.mVolumeLastTime + 0) {
            this.mVolumeLastTime = currentTimeMillis;
            Service findServiceFromSelectedDevice = ClingUtils.findServiceFromSelectedDevice(ClingManager.RENDERING_CONTROL_SERVICE);
            if (!Utils.isNull(findServiceFromSelectedDevice)) {
                ControlPoint controlPoint = ClingUtils.getControlPoint();
                if (!Utils.isNull(controlPoint)) {
                    controlPoint.execute(new SetVolume(findServiceFromSelectedDevice, i) { // from class: com.dlna.upnp.control.ClingPlayControl.7
                        @Override // org.fourthline.cling.support.renderingcontrol.callback.SetVolume, org.fourthline.cling.controlpoint.ActionCallback
                        public void success(ActionInvocation actionInvocation) {
                            if (Utils.isNotNull(controlCallback)) {
                                controlCallback.success(new ClingResponse(actionInvocation));
                            }
                        }

                        @Override // org.fourthline.cling.controlpoint.ActionCallback
                        public void failure(ActionInvocation actionInvocation, UpnpResponse upnpResponse, String str) {
                            if (Utils.isNotNull(controlCallback)) {
                                controlCallback.fail(new ClingResponse(actionInvocation, upnpResponse, str));
                            }
                        }
                    });
                }
            }
        }
    }

    @Override // com.dlna.upnp.control.IPlayControl
    public void setMute(boolean z, @Nullable final ControlCallback controlCallback) {
        Service findServiceFromSelectedDevice = ClingUtils.findServiceFromSelectedDevice(ClingManager.RENDERING_CONTROL_SERVICE);
        if (!Utils.isNull(findServiceFromSelectedDevice)) {
            ControlPoint controlPoint = ClingUtils.getControlPoint();
            if (!Utils.isNull(controlPoint)) {
                controlPoint.execute(new SetMute(findServiceFromSelectedDevice, z) { // from class: com.dlna.upnp.control.ClingPlayControl.8
                    @Override // org.fourthline.cling.support.renderingcontrol.callback.SetMute, org.fourthline.cling.controlpoint.ActionCallback
                    public void success(ActionInvocation actionInvocation) {
                        if (Utils.isNotNull(controlCallback)) {
                            controlCallback.success(new ClingResponse(actionInvocation));
                        }
                    }

                    @Override // org.fourthline.cling.controlpoint.ActionCallback
                    public void failure(ActionInvocation actionInvocation, UpnpResponse upnpResponse, String str) {
                        if (Utils.isNotNull(controlCallback)) {
                            controlCallback.fail(new ClingResponse(actionInvocation, upnpResponse, str));
                        }
                    }
                });
            }
        }
    }

    private void setAVTransportURI(String str, String str2, final ControlCallback controlCallback) {
        if (!Utils.isNull(str)) {
            String pushMediaToRender = pushMediaToRender(str, "id", str2, "0");
            Service findServiceFromSelectedDevice = ClingUtils.findServiceFromSelectedDevice(ClingManager.AV_TRANSPORT_SERVICE);
            if (!Utils.isNull(findServiceFromSelectedDevice)) {
                ControlPoint controlPoint = ClingUtils.getControlPoint();
                if (!Utils.isNull(controlPoint)) {
                    controlPoint.execute(new SetAVTransportURI(findServiceFromSelectedDevice, str, pushMediaToRender) { // from class: com.dlna.upnp.control.ClingPlayControl.9
                        @Override // org.fourthline.cling.support.avtransport.callback.SetAVTransportURI, org.fourthline.cling.controlpoint.ActionCallback
                        public void success(ActionInvocation actionInvocation) {
                            super.success(actionInvocation);
                            if (Utils.isNotNull(controlCallback)) {
                                controlCallback.success(new ClingResponse(actionInvocation));
                            }
                        }

                        @Override // org.fourthline.cling.controlpoint.ActionCallback
                        public void failure(ActionInvocation actionInvocation, UpnpResponse upnpResponse, String str3) {
                            if (Utils.isNotNull(controlCallback)) {
                                controlCallback.fail(new ClingResponse(actionInvocation, upnpResponse, str3));
                            }
                        }
                    });
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setAVTransportURI(String str, String str2, String str3, String str4, final ControlCallback controlCallback) {
        if (!Utils.isNull(str)) {
            String pushMediaToRender = pushMediaToRender(str, str2, str3, str4);
            Service findServiceFromSelectedDevice = ClingUtils.findServiceFromSelectedDevice(ClingManager.AV_TRANSPORT_SERVICE);
            if (!Utils.isNull(findServiceFromSelectedDevice)) {
                ControlPoint controlPoint = ClingUtils.getControlPoint();
                if (!Utils.isNull(controlPoint)) {
                    controlPoint.execute(new SetAVTransportURI(findServiceFromSelectedDevice, str, pushMediaToRender) { // from class: com.dlna.upnp.control.ClingPlayControl.10
                        @Override // org.fourthline.cling.support.avtransport.callback.SetAVTransportURI, org.fourthline.cling.controlpoint.ActionCallback
                        public void success(ActionInvocation actionInvocation) {
                            super.success(actionInvocation);
                            if (Utils.isNotNull(controlCallback)) {
                                controlCallback.success(new ClingResponse(actionInvocation));
                            }
                        }

                        @Override // org.fourthline.cling.controlpoint.ActionCallback
                        public void failure(ActionInvocation actionInvocation, UpnpResponse upnpResponse, String str5) {
                            if (Utils.isNotNull(controlCallback)) {
                                controlCallback.fail(new ClingResponse(actionInvocation, upnpResponse, str5));
                            }
                        }
                    });
                }
            }
        }
    }

    @Override // com.dlna.upnp.control.IPlayControl
    public void getPositionInfo(final ControlReceiveCallback controlReceiveCallback) {
        Service findServiceFromSelectedDevice = ClingUtils.findServiceFromSelectedDevice(ClingManager.AV_TRANSPORT_SERVICE);
        if (!Utils.isNull(findServiceFromSelectedDevice)) {
            Log.d(TAG, "Found media render service in device, sending get position");
            GetPositionInfo getPositionInfo = new GetPositionInfo(findServiceFromSelectedDevice) { // from class: com.dlna.upnp.control.ClingPlayControl.11
                @Override // org.fourthline.cling.controlpoint.ActionCallback
                public void failure(ActionInvocation actionInvocation, UpnpResponse upnpResponse, String str) {
                    if (Utils.isNotNull(controlReceiveCallback)) {
                        controlReceiveCallback.fail(new ClingPositionResponse(actionInvocation, upnpResponse, str));
                    }
                }

                @Override // org.fourthline.cling.support.avtransport.callback.GetPositionInfo, org.fourthline.cling.controlpoint.ActionCallback
                public void success(ActionInvocation actionInvocation) {
                    super.success(actionInvocation);
                    if (Utils.isNotNull(controlReceiveCallback)) {
                        controlReceiveCallback.success(new ClingPositionResponse(actionInvocation));
                    }
                }

                @Override // org.fourthline.cling.support.avtransport.callback.GetPositionInfo
                public void received(ActionInvocation actionInvocation, PositionInfo positionInfo) {
                    if (Utils.isNotNull(controlReceiveCallback)) {
                        controlReceiveCallback.receive(new ClingPositionResponse(actionInvocation, positionInfo));
                    }
                }
            };
            ControlPoint controlPoint = ClingUtils.getControlPoint();
            if (!Utils.isNull(controlPoint)) {
                controlPoint.execute(getPositionInfo);
            }
        }
    }

    @Override // com.dlna.upnp.control.IPlayControl
    public void getVolume(final ControlReceiveCallback controlReceiveCallback) {
        Service findServiceFromSelectedDevice = ClingUtils.findServiceFromSelectedDevice(ClingManager.RENDERING_CONTROL_SERVICE);
        if (!Utils.isNull(findServiceFromSelectedDevice)) {
            GetVolume getVolume = new GetVolume(findServiceFromSelectedDevice) { // from class: com.dlna.upnp.control.ClingPlayControl.12
                @Override // org.fourthline.cling.support.renderingcontrol.callback.GetVolume
                public void received(ActionInvocation actionInvocation, int i) {
                    if (Utils.isNotNull(controlReceiveCallback)) {
                        controlReceiveCallback.receive(new ClingVolumeResponse(actionInvocation, Integer.valueOf(i)));
                    }
                }

                @Override // org.fourthline.cling.controlpoint.ActionCallback
                public void failure(ActionInvocation actionInvocation, UpnpResponse upnpResponse, String str) {
                    if (Utils.isNotNull(controlReceiveCallback)) {
                        controlReceiveCallback.fail(new ClingVolumeResponse(actionInvocation, upnpResponse, str));
                    }
                }
            };
            ControlPoint controlPoint = ClingUtils.getControlPoint();
            if (!Utils.isNull(controlPoint)) {
                controlPoint.execute(getVolume);
            }
        }
    }

    public int getCurrentState() {
        return this.mCurrentState;
    }

    public void setCurrentState(int i) {
        if (this.mCurrentState != i) {
            this.mCurrentState = i;
        }
    }

    private String pushMediaToRender(String str, String str2, String str3, String str4) {
        String createItemMetadata = createItemMetadata(new VideoItem(str2, "0", str3, "unknow", new Res(new MimeType("*", "*"), (Long) 0L, str)));
        String str5 = TAG;
        Log.e(str5, "metadata: " + createItemMetadata);
        return createItemMetadata;
    }

    private String createItemMetadata(DIDLObject dIDLObject) {
        StringBuilder sb = new StringBuilder();
        sb.append(DIDL_LITE_HEADER);
        Object[] objArr = new Object[3];
        objArr[0] = dIDLObject.getId();
        objArr[1] = dIDLObject.getParentID();
        objArr[2] = dIDLObject.isRestricted() ? "1" : "0";
        sb.append(String.format("<item id=\"%s\" parentID=\"%s\" restricted=\"%s\">", objArr));
        sb.append(String.format("<dc:title>%s</dc:title>", dIDLObject.getTitle()));
        String creator = dIDLObject.getCreator();
        if (creator != null) {
            creator = creator.replaceAll("<", "_").replaceAll(">", "_");
        }
        sb.append(String.format("<upnp:artist>%s</upnp:artist>", creator));
        sb.append(String.format("<upnp:class>%s</upnp:class>", dIDLObject.getClazz().getValue()));
        sb.append(String.format("<dc:date>%s</dc:date>", new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss").format(new Date())));
        Res firstResource = dIDLObject.getFirstResource();
        if (firstResource != null) {
            ProtocolInfo protocolInfo = firstResource.getProtocolInfo();
            String str = "";
            String format = protocolInfo != null ? String.format("protocolInfo=\"%s:%s:%s:%s\"", protocolInfo.getProtocol(), protocolInfo.getNetwork(), protocolInfo.getContentFormatMimeType(), protocolInfo.getAdditionalInfo()) : str;
            String str2 = TAG;
            Log.e(str2, "protocolinfo: " + format);
            String format2 = (firstResource.getResolution() == null || firstResource.getResolution().length() <= 0) ? str : String.format("resolution=\"%s\"", firstResource.getResolution());
            if (firstResource.getDuration() != null && firstResource.getDuration().length() > 0) {
                str = String.format("duration=\"%s\"", firstResource.getDuration());
            }
            sb.append(String.format("<res %s %s %s>", format, format2, str));
            sb.append(firstResource.getValue());
            sb.append("</res>");
        }
        sb.append("</item>");
        sb.append(DIDL_LITE_FOOTER);
        return sb.toString();
    }
}
