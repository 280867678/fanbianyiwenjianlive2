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

/* loaded from: classes2.dex */
public class CognitoDevice {

    /* renamed from: a */
    private static final String f6886a = "device_name";

    /* renamed from: b */
    private static final String f6887b = "remembered";

    /* renamed from: c */
    private static final String f6888c = "not_remembered";

    /* renamed from: d */
    private final String f6889d;

    /* renamed from: e */
    private CognitoUserAttributes f6890e;

    /* renamed from: f */
    private final Date f6891f;

    /* renamed from: g */
    private Date f6892g;

    /* renamed from: h */
    private Date f6893h;

    /* renamed from: i */
    private final CognitoUser f6894i;

    /* renamed from: j */
    private final Context f6895j;

    public CognitoDevice(String str, CognitoUserAttributes cognitoUserAttributes, Date date, Date date2, Date date3, CognitoUser cognitoUser, Context context) {
        this.f6889d = str;
        this.f6890e = cognitoUserAttributes;
        this.f6891f = date;
        this.f6892g = date2;
        this.f6893h = date3;
        this.f6894i = cognitoUser;
        this.f6895j = context;
    }

    public CognitoDevice(DeviceType deviceType, CognitoUser cognitoUser, Context context) {
        this.f6889d = deviceType.getDeviceKey();
        this.f6890e = new CognitoUserAttributes(deviceType.getDeviceAttributes());
        this.f6891f = deviceType.getDeviceCreateDate();
        this.f6892g = deviceType.getDeviceLastModifiedDate();
        this.f6893h = deviceType.getDeviceLastModifiedDate();
        this.f6894i = cognitoUser;
        this.f6895j = context;
    }

    /* renamed from: a */
    public String m65301a() {
        return this.f6889d;
    }

    /* renamed from: b */
    public CognitoUserAttributes m65291b() {
        return this.f6890e;
    }

    /* renamed from: a */
    public String m65292a(String str) {
        try {
            return this.f6890e.m65145a().get(str);
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: c */
    public String m65286c() {
        return m65292a("device_name");
    }

    /* renamed from: d */
    public Date m65284d() {
        return this.f6891f;
    }

    /* renamed from: e */
    public Date m65282e() {
        return this.f6892g;
    }

    /* renamed from: f */
    public Date m65280f() {
        return this.f6893h;
    }

    /* renamed from: a */
    public void m65294a(final GenericHandler genericHandler) {
        if (genericHandler != null) {
            new Thread(new Runnable() { // from class: com.amazonaws.mobileconnectors.cognitoidentityprovider.CognitoDevice.1
                @Override // java.lang.Runnable
                public void run() {
                    Runnable runnable;
                    Handler handler = new Handler(CognitoDevice.this.f6895j.getMainLooper());
                    try {
                        CognitoDevice.this.m65293a(CognitoDevice.this.m65288b(CognitoDevice.this.f6894i.m65172d()).getDevice());
                        runnable = new Runnable() { // from class: com.amazonaws.mobileconnectors.cognitoidentityprovider.CognitoDevice.1.1
                            @Override // java.lang.Runnable
                            public void run() {
                                genericHandler.mo65050a();
                            }
                        };
                    } catch (Exception e) {
                        runnable = new Runnable() { // from class: com.amazonaws.mobileconnectors.cognitoidentityprovider.CognitoDevice.1.2
                            @Override // java.lang.Runnable
                            public void run() {
                                genericHandler.mo65049a(e);
                            }
                        };
                    }
                    handler.post(runnable);
                }
            }).start();
            return;
        }
        throw new CognitoParameterInvalidException("callback is null");
    }

    /* renamed from: b */
    public void m65287b(GenericHandler genericHandler) {
        if (genericHandler != null) {
            try {
                m65293a(m65288b(this.f6894i.m65172d()).getDevice());
                genericHandler.mo65050a();
            } catch (Exception e) {
                genericHandler.mo65049a(e);
            }
        } else {
            throw new CognitoParameterInvalidException("callback is null");
        }
    }

    /* renamed from: c */
    public void m65285c(final GenericHandler genericHandler) {
        if (genericHandler != null) {
            new Thread(new Runnable() { // from class: com.amazonaws.mobileconnectors.cognitoidentityprovider.CognitoDevice.2
                @Override // java.lang.Runnable
                public void run() {
                    Runnable runnable;
                    Handler handler = new Handler(CognitoDevice.this.f6895j.getMainLooper());
                    try {
                        CognitoDevice.this.m65296a(CognitoDevice.this.f6894i.m65172d());
                        runnable = new Runnable() { // from class: com.amazonaws.mobileconnectors.cognitoidentityprovider.CognitoDevice.2.1
                            @Override // java.lang.Runnable
                            public void run() {
                                genericHandler.mo65050a();
                            }
                        };
                    } catch (Exception e) {
                        runnable = new Runnable() { // from class: com.amazonaws.mobileconnectors.cognitoidentityprovider.CognitoDevice.2.2
                            @Override // java.lang.Runnable
                            public void run() {
                                genericHandler.mo65049a(e);
                            }
                        };
                    }
                    handler.post(runnable);
                }
            }).start();
            return;
        }
        throw new CognitoParameterInvalidException("callback is null");
    }

    /* renamed from: d */
    public void m65283d(GenericHandler genericHandler) {
        if (genericHandler != null) {
            try {
                m65296a(this.f6894i.m65172d());
                genericHandler.mo65050a();
            } catch (Exception e) {
                genericHandler.mo65049a(e);
            }
        } else {
            throw new CognitoParameterInvalidException("callback is null");
        }
    }

    /* renamed from: e */
    public void m65281e(final GenericHandler genericHandler) {
        if (genericHandler != null) {
            new Thread(new Runnable() { // from class: com.amazonaws.mobileconnectors.cognitoidentityprovider.CognitoDevice.3
                @Override // java.lang.Runnable
                public void run() {
                    Runnable runnable;
                    Handler handler = new Handler(CognitoDevice.this.f6895j.getMainLooper());
                    try {
                        CognitoDevice.this.m65295a(CognitoDevice.this.f6894i.m65172d(), CognitoDevice.f6887b);
                        runnable = new Runnable() { // from class: com.amazonaws.mobileconnectors.cognitoidentityprovider.CognitoDevice.3.1
                            @Override // java.lang.Runnable
                            public void run() {
                                genericHandler.mo65050a();
                            }
                        };
                    } catch (Exception e) {
                        runnable = new Runnable() { // from class: com.amazonaws.mobileconnectors.cognitoidentityprovider.CognitoDevice.3.2
                            @Override // java.lang.Runnable
                            public void run() {
                                genericHandler.mo65049a(e);
                            }
                        };
                    }
                    handler.post(runnable);
                }
            }).start();
            return;
        }
        throw new CognitoParameterInvalidException("callback is null");
    }

    /* renamed from: f */
    public void m65279f(GenericHandler genericHandler) {
        if (genericHandler != null) {
            try {
                m65295a(this.f6894i.m65172d(), f6887b);
            } catch (Exception e) {
                genericHandler.mo65049a(e);
            }
        } else {
            throw new CognitoParameterInvalidException("callback is null");
        }
    }

    /* renamed from: g */
    public void m65278g(final GenericHandler genericHandler) {
        if (genericHandler != null) {
            new Thread(new Runnable() { // from class: com.amazonaws.mobileconnectors.cognitoidentityprovider.CognitoDevice.4
                @Override // java.lang.Runnable
                public void run() {
                    Runnable runnable;
                    Handler handler = new Handler(CognitoDevice.this.f6895j.getMainLooper());
                    try {
                        CognitoDevice.this.m65295a(CognitoDevice.this.f6894i.m65172d(), CognitoDevice.f6888c);
                        runnable = new Runnable() { // from class: com.amazonaws.mobileconnectors.cognitoidentityprovider.CognitoDevice.4.1
                            @Override // java.lang.Runnable
                            public void run() {
                                genericHandler.mo65050a();
                            }
                        };
                    } catch (Exception e) {
                        runnable = new Runnable() { // from class: com.amazonaws.mobileconnectors.cognitoidentityprovider.CognitoDevice.4.2
                            @Override // java.lang.Runnable
                            public void run() {
                                genericHandler.mo65049a(e);
                            }
                        };
                    }
                    handler.post(runnable);
                }
            }).start();
            return;
        }
        throw new CognitoParameterInvalidException("callback is null");
    }

    /* renamed from: h */
    public void m65277h(GenericHandler genericHandler) {
        if (genericHandler != null) {
            try {
                m65295a(this.f6894i.m65172d(), f6888c);
            } catch (Exception e) {
                genericHandler.mo65049a(e);
            }
        } else {
            throw new CognitoParameterInvalidException("callback is null");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m65296a(CognitoUserSession cognitoUserSession) {
        if (cognitoUserSession == null || !cognitoUserSession.m65119d()) {
            throw new CognitoNotAuthorizedException("User is not authorized");
        } else if (this.f6889d != null) {
            ForgetDeviceRequest forgetDeviceRequest = new ForgetDeviceRequest();
            forgetDeviceRequest.setAccessToken(cognitoUserSession.m65121b().m65037a());
            forgetDeviceRequest.setDeviceKey(this.f6889d);
            this.f6894i.m65180c().mo64378a(forgetDeviceRequest);
        } else {
            throw new CognitoParameterInvalidException("Device key is null");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public GetDeviceResult m65288b(CognitoUserSession cognitoUserSession) {
        if (cognitoUserSession == null || !cognitoUserSession.m65119d()) {
            throw new CognitoNotAuthorizedException("User is not authorized");
        } else if (this.f6889d != null) {
            GetDeviceRequest getDeviceRequest = new GetDeviceRequest();
            getDeviceRequest.setAccessToken(cognitoUserSession.m65121b().m65037a());
            getDeviceRequest.setDeviceKey(this.f6889d);
            return this.f6894i.m65180c().mo64375a(getDeviceRequest);
        } else {
            throw new CognitoParameterInvalidException("Device key is null");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public UpdateDeviceStatusResult m65295a(CognitoUserSession cognitoUserSession, String str) {
        if (cognitoUserSession == null || !cognitoUserSession.m65119d()) {
            throw new CognitoNotAuthorizedException("User is not authorized");
        } else if (this.f6889d != null) {
            UpdateDeviceStatusRequest updateDeviceStatusRequest = new UpdateDeviceStatusRequest();
            updateDeviceStatusRequest.setAccessToken(cognitoUserSession.m65121b().m65037a());
            updateDeviceStatusRequest.setDeviceKey(this.f6889d);
            updateDeviceStatusRequest.setDeviceRememberedStatus(str);
            return this.f6894i.m65180c().mo64342a(updateDeviceStatusRequest);
        } else {
            throw new CognitoParameterInvalidException("Device key is invalid");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m65293a(DeviceType deviceType) {
        if (deviceType == null) {
            throw new CognitoInternalErrorException("Service returned null object, this object was not updated");
        } else if (deviceType.getDeviceKey().equals(this.f6889d)) {
            this.f6890e = new CognitoUserAttributes(deviceType.getDeviceAttributes());
            this.f6892g = deviceType.getDeviceLastModifiedDate();
            this.f6893h = deviceType.getDeviceLastModifiedDate();
        } else {
            throw new CognitoInternalErrorException("Service error, this object was not updated");
        }
    }
}
