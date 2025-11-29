package com.amazonaws.mobileconnectors.cognitoidentityprovider;

import android.content.Context;
import android.os.Handler;
import com.amazonaws.mobileconnectors.cognitoidentityprovider.exceptions.CognitoInternalErrorException;
import com.amazonaws.mobileconnectors.cognitoidentityprovider.exceptions.CognitoNotAuthorizedException;
import com.amazonaws.mobileconnectors.cognitoidentityprovider.exceptions.CognitoParameterInvalidException;
import com.amazonaws.mobileconnectors.cognitoidentityprovider.handlers.GenericHandler;
import com.amazonaws.services.cognitoidentityprovider.model.DeviceType;
import com.amazonaws.services.cognitoidentityprovider.model.ForgetDeviceRequest;
import com.amazonaws.services.cognitoidentityprovider.model.GetDeviceRequest;
import com.amazonaws.services.cognitoidentityprovider.model.GetDeviceResult;
import com.amazonaws.services.cognitoidentityprovider.model.UpdateDeviceStatusRequest;
import com.amazonaws.services.cognitoidentityprovider.model.UpdateDeviceStatusResult;
import java.util.Date;

public class CognitoDevice {
    private static final String DEVICE_NAME_ATTRIBUTE = "device_name";
    private static final String DEVICE_TYPE_NOT_REMEMBERED = "not_remembered";
    private static final String DEVICE_TYPE_REMEMBERED = "remembered";
    private final Context context;
    private final Date createDate;
    private CognitoUserAttributes deviceAttributes;
    private final String deviceKey;
    private Date lastAccessedDate;
    private Date lastModifiedDate;
    private final CognitoUser user;

    public CognitoDevice(String str, CognitoUserAttributes cognitoUserAttributes, Date date, Date date2, Date date3, CognitoUser cognitoUser, Context context) {
        this.deviceKey = str;
        this.deviceAttributes = cognitoUserAttributes;
        this.createDate = date;
        this.lastModifiedDate = date2;
        this.lastAccessedDate = date3;
        this.user = cognitoUser;
        this.context = context;
    }

    public CognitoDevice(DeviceType deviceType, CognitoUser cognitoUser, Context context) {
        this.deviceKey = deviceType.getDeviceKey();
        this.deviceAttributes = new CognitoUserAttributes(deviceType.getDeviceAttributes());
        this.createDate = deviceType.getDeviceCreateDate();
        this.lastModifiedDate = deviceType.getDeviceLastModifiedDate();
        this.lastAccessedDate = deviceType.getDeviceLastModifiedDate();
        this.user = cognitoUser;
        this.context = context;
    }

    public String getDeviceKey() {
        return this.deviceKey;
    }

    public CognitoUserAttributes getDeviceAttributes() {
        return this.deviceAttributes;
    }

    public java.lang.String getDeviceAttribute(java.lang.String r2) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r1 = this;
        r0 = r1.deviceAttributes;	 Catch:{ Exception -> 0x000d }
        r0 = r0.getAttributes();	 Catch:{ Exception -> 0x000d }
        r2 = r0.get(r2);	 Catch:{ Exception -> 0x000d }
        r2 = (java.lang.String) r2;	 Catch:{ Exception -> 0x000d }
        return r2;
    L_0x000d:
        r2 = 0;
        return r2;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.amazonaws.mobileconnectors.cognitoidentityprovider.CognitoDevice.getDeviceAttribute(java.lang.String):java.lang.String");
    }

    public String getDeviceName() {
        return getDeviceAttribute(DEVICE_NAME_ATTRIBUTE);
    }

    public Date getCreateDate() {
        return this.createDate;
    }

    public Date getLastModifiedDate() {
        return this.lastModifiedDate;
    }

    public Date getLastAccessedDate() {
        return this.lastAccessedDate;
    }

    public void getDeviceInBackground(final GenericHandler genericHandler) {
        if (genericHandler != null) {
            new Thread(new Runnable() {
                public void run() {
                    Runnable anonymousClass1;
                    Handler handler = new Handler(CognitoDevice.this.context.getMainLooper());
                    try {
                        CognitoDevice.this.updateThis(CognitoDevice.this.getDeviceInternal(CognitoDevice.this.user.getCachedSession()).getDevice());
                        anonymousClass1 = new Runnable() {
                            public void run() {
                                genericHandler.onSuccess();
                            }
                        };
                    } catch (final Exception e) {
                        anonymousClass1 = new Runnable() {
                            public void run() {
                                genericHandler.onFailure(e);
                            }
                        };
                    }
                    handler.post(anonymousClass1);
                }
            }).start();
            return;
        }
        throw new CognitoParameterInvalidException("callback is null");
    }

    public void getDevice(GenericHandler genericHandler) {
        if (genericHandler != null) {
            try {
                updateThis(getDeviceInternal(this.user.getCachedSession()).getDevice());
                genericHandler.onSuccess();
                return;
            } catch (Exception e) {
                genericHandler.onFailure(e);
                return;
            }
        }
        throw new CognitoParameterInvalidException("callback is null");
    }

    public void forgetDeviceInBackground(final GenericHandler genericHandler) {
        if (genericHandler != null) {
            new Thread(new Runnable() {
                public void run() {
                    Runnable anonymousClass1;
                    Handler handler = new Handler(CognitoDevice.this.context.getMainLooper());
                    try {
                        CognitoDevice.this.forgetDeviceInternal(CognitoDevice.this.user.getCachedSession());
                        anonymousClass1 = new Runnable() {
                            public void run() {
                                genericHandler.onSuccess();
                            }
                        };
                    } catch (final Exception e) {
                        anonymousClass1 = new Runnable() {
                            public void run() {
                                genericHandler.onFailure(e);
                            }
                        };
                    }
                    handler.post(anonymousClass1);
                }
            }).start();
            return;
        }
        throw new CognitoParameterInvalidException("callback is null");
    }

    public void forgetDevice(GenericHandler genericHandler) {
        if (genericHandler != null) {
            try {
                forgetDeviceInternal(this.user.getCachedSession());
                genericHandler.onSuccess();
                return;
            } catch (Exception e) {
                genericHandler.onFailure(e);
                return;
            }
        }
        throw new CognitoParameterInvalidException("callback is null");
    }

    public void rememberThisDeviceInBackground(final GenericHandler genericHandler) {
        if (genericHandler != null) {
            new Thread(new Runnable() {
                public void run() {
                    Runnable anonymousClass1;
                    Handler handler = new Handler(CognitoDevice.this.context.getMainLooper());
                    try {
                        CognitoDevice.this.updateDeviceStatusInternal(CognitoDevice.this.user.getCachedSession(), CognitoDevice.DEVICE_TYPE_REMEMBERED);
                        anonymousClass1 = new Runnable() {
                            public void run() {
                                genericHandler.onSuccess();
                            }
                        };
                    } catch (final Exception e) {
                        anonymousClass1 = new Runnable() {
                            public void run() {
                                genericHandler.onFailure(e);
                            }
                        };
                    }
                    handler.post(anonymousClass1);
                }
            }).start();
            return;
        }
        throw new CognitoParameterInvalidException("callback is null");
    }

    public void rememberThisDevice(GenericHandler genericHandler) {
        if (genericHandler != null) {
            try {
                updateDeviceStatusInternal(this.user.getCachedSession(), DEVICE_TYPE_REMEMBERED);
                return;
            } catch (Exception e) {
                genericHandler.onFailure(e);
                return;
            }
        }
        throw new CognitoParameterInvalidException("callback is null");
    }

    public void doNotRememberThisDeviceInBackground(final GenericHandler genericHandler) {
        if (genericHandler != null) {
            new Thread(new Runnable() {
                public void run() {
                    Runnable anonymousClass1;
                    Handler handler = new Handler(CognitoDevice.this.context.getMainLooper());
                    try {
                        CognitoDevice.this.updateDeviceStatusInternal(CognitoDevice.this.user.getCachedSession(), CognitoDevice.DEVICE_TYPE_NOT_REMEMBERED);
                        anonymousClass1 = new Runnable() {
                            public void run() {
                                genericHandler.onSuccess();
                            }
                        };
                    } catch (final Exception e) {
                        anonymousClass1 = new Runnable() {
                            public void run() {
                                genericHandler.onFailure(e);
                            }
                        };
                    }
                    handler.post(anonymousClass1);
                }
            }).start();
            return;
        }
        throw new CognitoParameterInvalidException("callback is null");
    }

    public void doNotRememberThisDevice(GenericHandler genericHandler) {
        if (genericHandler != null) {
            try {
                updateDeviceStatusInternal(this.user.getCachedSession(), DEVICE_TYPE_NOT_REMEMBERED);
                return;
            } catch (Exception e) {
                genericHandler.onFailure(e);
                return;
            }
        }
        throw new CognitoParameterInvalidException("callback is null");
    }

    private void forgetDeviceInternal(CognitoUserSession cognitoUserSession) {
        if (cognitoUserSession == null || !cognitoUserSession.isValid()) {
            throw new CognitoNotAuthorizedException("User is not authorized");
        } else if (this.deviceKey != null) {
            ForgetDeviceRequest forgetDeviceRequest = new ForgetDeviceRequest();
            forgetDeviceRequest.setAccessToken(cognitoUserSession.getAccessToken().getJWTToken());
            forgetDeviceRequest.setDeviceKey(this.deviceKey);
            this.user.getCognitoIdentityProviderClient().forgetDevice(forgetDeviceRequest);
        } else {
            throw new CognitoParameterInvalidException("Device key is null");
        }
    }

    private GetDeviceResult getDeviceInternal(CognitoUserSession cognitoUserSession) {
        if (cognitoUserSession == null || !cognitoUserSession.isValid()) {
            throw new CognitoNotAuthorizedException("User is not authorized");
        } else if (this.deviceKey != null) {
            GetDeviceRequest getDeviceRequest = new GetDeviceRequest();
            getDeviceRequest.setAccessToken(cognitoUserSession.getAccessToken().getJWTToken());
            getDeviceRequest.setDeviceKey(this.deviceKey);
            return this.user.getCognitoIdentityProviderClient().getDevice(getDeviceRequest);
        } else {
            throw new CognitoParameterInvalidException("Device key is null");
        }
    }

    private UpdateDeviceStatusResult updateDeviceStatusInternal(CognitoUserSession cognitoUserSession, String str) {
        if (cognitoUserSession == null || !cognitoUserSession.isValid()) {
            throw new CognitoNotAuthorizedException("User is not authorized");
        } else if (this.deviceKey != null) {
            UpdateDeviceStatusRequest updateDeviceStatusRequest = new UpdateDeviceStatusRequest();
            updateDeviceStatusRequest.setAccessToken(cognitoUserSession.getAccessToken().getJWTToken());
            updateDeviceStatusRequest.setDeviceKey(this.deviceKey);
            updateDeviceStatusRequest.setDeviceRememberedStatus(str);
            return this.user.getCognitoIdentityProviderClient().updateDeviceStatus(updateDeviceStatusRequest);
        } else {
            throw new CognitoParameterInvalidException("Device key is invalid");
        }
    }

    private void updateThis(DeviceType deviceType) {
        if (deviceType == null) {
            throw new CognitoInternalErrorException("Service returned null object, this object was not updated");
        } else if (deviceType.getDeviceKey().equals(this.deviceKey)) {
            this.deviceAttributes = new CognitoUserAttributes(deviceType.getDeviceAttributes());
            this.lastModifiedDate = deviceType.getDeviceLastModifiedDate();
            this.lastAccessedDate = deviceType.getDeviceLastModifiedDate();
        } else {
            throw new CognitoInternalErrorException("Service error, this object was not updated");
        }
    }
}
