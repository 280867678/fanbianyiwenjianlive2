package f.a.a.a;

import a.b.a.g0;
import com.taobao.tao.remotebusiness.b.e;
import f.b.c.d;
import f.b.c.e;
import f.c.d.i;
import f.c.j.a;
import java.util.HashMap;

/* compiled from: ErrorCodeMappingAfterFilter.java */
/* loaded from: classes.dex */
public final class b implements f.a.a.b {
    @Override // f.a.a.f
    @g0
    public final String a() {
        return "mtopsdk.ErrorCodeMappingAfterFilter";
    }

    @Override // f.a.a.b
    public final String a(e eVar) {
        String str = eVar.h;
        if (!f.c.f.e.m().h()) {
            f.b.c.e.c("mtopsdk.ErrorCodeMappingAfterFilter", str, "GlobalErrorCodeMappingOpen=false,Don't do ErrorCode Mapping.");
            return "CONTINUE";
        }
        i iVar = eVar.c;
        if (iVar.s()) {
            return "CONTINUE";
        }
        try {
            if (iVar.y()) {
                eVar.g.f11633b = true;
            }
            if (iVar.x()) {
                iVar.o = a.b(iVar.l());
                iVar.n = a.a(iVar.i(), iVar.o);
                String str2 = f.c.f.e.errorMappingMsgMap.get(a.AbstractC0326a.NETWORK_ERROR_MAPPING);
                if (str2 == null) {
                    str2 = a.b.NETWORK_MAPPING_MSG;
                }
                iVar.c(str2);
                eVar.g.v = 1;
                return "CONTINUE";
            }
            eVar.g.v = 2;
            if (!iVar.p() && !iVar.r()) {
                if (iVar.w()) {
                    if (d.a(iVar.o)) {
                        String b2 = a.b(iVar.l());
                        if (!d.c(b2)) {
                            b2 = a.UNKNOWN_SERVER_MAPPING_CODE_SUFFIX;
                        }
                        iVar.o = b2;
                    }
                    iVar.n = a.a(iVar.i(), iVar.o);
                    String str3 = f.c.f.e.errorMappingMsgMap.get(a.AbstractC0326a.SERVICE_ERROR_MAPPING);
                    if (str3 == null) {
                        str3 = a.b.SERVICE_MAPPING_MSG;
                    }
                    iVar.c(str3);
                    f.b.c.e.b("mtopsdk.ErrorCodeMappingAfterFilter", str, iVar.j());
                    f.b.c.e.b("mtopsdk.ErrorCodeMappingAfterFilter", str, eVar.b.d());
                    if (f.c.i.b.a() != null) {
                        HashMap hashMap = new HashMap();
                        hashMap.put("key_data_request", eVar.b.d());
                        hashMap.put("key_data_response", iVar.j());
                        hashMap.put("key_data_seq", eVar.h);
                        f.c.i.b.a();
                        iVar.f();
                    }
                    return "CONTINUE";
                } else if (iVar.v()) {
                    String l = iVar.l();
                    String b3 = a.b(l);
                    if (l != null && l.startsWith(a.ERRCODE_GENERATE_MTOP_SIGN_ERROR)) {
                        b3 = a.MAPPING_CODE_GENERATE_MTOP_SIGN_ERROR;
                    }
                    if (!d.c(b3)) {
                        b3 = a.UNKNOWN_CLIENT_MAPPING_CODE_SUFFIX;
                    }
                    iVar.o = b3;
                    iVar.n = a.a(iVar.i(), iVar.o);
                    String str4 = f.c.f.e.errorMappingMsgMap.get(a.AbstractC0326a.SERVICE_ERROR_MAPPING);
                    if (str4 == null) {
                        str4 = a.b.SERVICE_MAPPING_MSG;
                    }
                    iVar.c(str4);
                    f.b.c.e.b("mtopsdk.ErrorCodeMappingAfterFilter", str, iVar.j());
                    f.b.c.e.b("mtopsdk.ErrorCodeMappingAfterFilter", str, eVar.b.d());
                    if (f.c.i.b.a() != null) {
                        HashMap hashMap2 = new HashMap();
                        hashMap2.put("key_data_request", eVar.b.d());
                        hashMap2.put("key_data_response", iVar.j());
                        hashMap2.put("key_data_seq", eVar.h);
                        f.c.i.b.a();
                        iVar.f();
                    }
                    return "CONTINUE";
                } else {
                    eVar.g.v = 3;
                    if (d.c(iVar.o)) {
                        iVar.n = iVar.o;
                        f.b.c.e.b("mtopsdk.ErrorCodeMappingAfterFilter", str, iVar.j());
                        f.b.c.e.b("mtopsdk.ErrorCodeMappingAfterFilter", str, eVar.b.d());
                        if (f.c.i.b.a() != null) {
                            HashMap hashMap3 = new HashMap();
                            hashMap3.put("key_data_request", eVar.b.d());
                            hashMap3.put("key_data_response", iVar.j());
                            hashMap3.put("key_data_seq", eVar.h);
                            f.c.i.b.a();
                            iVar.f();
                        }
                        return "CONTINUE";
                    }
                    String l2 = iVar.l();
                    iVar.n = l2;
                    if (d.a(l2)) {
                        f.b.c.e.b("mtopsdk.ErrorCodeMappingAfterFilter", str, iVar.j());
                        f.b.c.e.b("mtopsdk.ErrorCodeMappingAfterFilter", str, eVar.b.d());
                        if (f.c.i.b.a() != null) {
                            HashMap hashMap4 = new HashMap();
                            hashMap4.put("key_data_request", eVar.b.d());
                            hashMap4.put("key_data_response", iVar.j());
                            hashMap4.put("key_data_seq", eVar.h);
                            f.c.i.b.a();
                            iVar.f();
                        }
                        return "CONTINUE";
                    } else if (!f.c.f.e.m().f()) {
                        f.b.c.e.c("mtopsdk.ErrorCodeMappingAfterFilter", str, "BizErrorCodeMappingOpen=false,Don't do BizErrorCode Mapping.");
                        f.b.c.e.b("mtopsdk.ErrorCodeMappingAfterFilter", str, iVar.j());
                        f.b.c.e.b("mtopsdk.ErrorCodeMappingAfterFilter", str, eVar.b.d());
                        if (f.c.i.b.a() != null) {
                            HashMap hashMap5 = new HashMap();
                            hashMap5.put("key_data_request", eVar.b.d());
                            hashMap5.put("key_data_response", iVar.j());
                            hashMap5.put("key_data_seq", eVar.h);
                            f.c.i.b.a();
                            iVar.f();
                        }
                        return "CONTINUE";
                    } else if (l2.length() == 17 && l2.charAt(1) == '-') {
                        f.b.c.e.b("mtopsdk.ErrorCodeMappingAfterFilter", str, iVar.j());
                        f.b.c.e.b("mtopsdk.ErrorCodeMappingAfterFilter", str, eVar.b.d());
                        if (f.c.i.b.a() != null) {
                            HashMap hashMap6 = new HashMap();
                            hashMap6.put("key_data_request", eVar.b.d());
                            hashMap6.put("key_data_response", iVar.j());
                            hashMap6.put("key_data_seq", eVar.h);
                            f.c.i.b.a();
                            iVar.f();
                        }
                        return "CONTINUE";
                    } else {
                        if (f.c.f.e.m().f11573b != null) {
                            String c2 = eVar.b.c();
                            if (f.c.f.e.m().f11573b.contains(c2)) {
                                if (f.b.c.e.a(e.a.InfoEnable)) {
                                    f.b.c.e.c("mtopsdk.ErrorCodeMappingAfterFilter", str, "apiKey in degradeBizErrorMappingApiSet,apiKey=" + c2);
                                }
                                f.b.c.e.b("mtopsdk.ErrorCodeMappingAfterFilter", str, iVar.j());
                                f.b.c.e.b("mtopsdk.ErrorCodeMappingAfterFilter", str, eVar.b.d());
                                if (f.c.i.b.a() != null) {
                                    HashMap hashMap7 = new HashMap();
                                    hashMap7.put("key_data_request", eVar.b.d());
                                    hashMap7.put("key_data_response", iVar.j());
                                    hashMap7.put("key_data_seq", eVar.h);
                                    f.c.i.b.a();
                                    iVar.f();
                                }
                                return "CONTINUE";
                            }
                        }
                        try {
                        } catch (Exception e2) {
                            f.b.c.e.a("mtopsdk.ErrorCodeMappingAfterFilter", str, "Mapping biz retCode to mappingCode error.retCode=" + l2, e2);
                        }
                        if (f.b.c.b.d(l2)) {
                            iVar.n = a.UNKNOWN_SERVICE_PROVIDER_MAPPING_CODE_SUFFIX;
                            f.b.c.e.b("mtopsdk.ErrorCodeMappingAfterFilter", str, "retCode contain chinese character,retCode=" + l2);
                            f.b.c.e.b("mtopsdk.ErrorCodeMappingAfterFilter", str, iVar.j());
                            f.b.c.e.b("mtopsdk.ErrorCodeMappingAfterFilter", str, eVar.b.d());
                            if (f.c.i.b.a() != null) {
                                HashMap hashMap8 = new HashMap();
                                hashMap8.put("key_data_request", eVar.b.d());
                                hashMap8.put("key_data_response", iVar.j());
                                hashMap8.put("key_data_seq", eVar.h);
                                f.c.i.b.a();
                                iVar.f();
                            }
                            return "CONTINUE";
                        }
                        String a2 = f.b.c.b.a(l2);
                        if (d.c(a2)) {
                            long c3 = f.c.f.e.m().c();
                            if (a2.length() <= c3 || c3 <= 0) {
                                iVar.n = a2;
                            } else {
                                iVar.n = a2.substring(0, (int) c3);
                            }
                        }
                        f.b.c.e.b("mtopsdk.ErrorCodeMappingAfterFilter", str, iVar.j());
                        f.b.c.e.b("mtopsdk.ErrorCodeMappingAfterFilter", str, eVar.b.d());
                        if (f.c.i.b.a() != null) {
                            HashMap hashMap9 = new HashMap();
                            hashMap9.put("key_data_request", eVar.b.d());
                            hashMap9.put("key_data_response", iVar.j());
                            hashMap9.put("key_data_seq", eVar.h);
                            f.c.i.b.a();
                            iVar.f();
                        }
                        return "CONTINUE";
                    }
                }
            }
            String b4 = a.b(iVar.l());
            if (!d.c(b4)) {
                b4 = a.UNKNOWN_SERVER_MAPPING_CODE_SUFFIX;
            }
            iVar.o = b4;
            iVar.n = a.a(iVar.i(), iVar.o);
            String str5 = f.c.f.e.errorMappingMsgMap.get(a.AbstractC0326a.FLOW_LIMIT_ERROR_MAPPING);
            if (str5 == null) {
                str5 = a.b.FLOW_LIMIT_MAPPING_MSG;
            }
            iVar.c(str5);
            f.b.c.e.b("mtopsdk.ErrorCodeMappingAfterFilter", str, iVar.j());
            f.b.c.e.b("mtopsdk.ErrorCodeMappingAfterFilter", str, eVar.b.d());
            if (f.c.i.b.a() != null) {
                HashMap hashMap10 = new HashMap();
                hashMap10.put("key_data_request", eVar.b.d());
                hashMap10.put("key_data_response", iVar.j());
                hashMap10.put("key_data_seq", eVar.h);
                f.c.i.b.a();
                iVar.f();
            }
            return "CONTINUE";
        } finally {
            f.b.c.e.b("mtopsdk.ErrorCodeMappingAfterFilter", str, iVar.j());
            f.b.c.e.b("mtopsdk.ErrorCodeMappingAfterFilter", str, eVar.b.d());
            if (f.c.i.b.a() != null) {
                HashMap hashMap11 = new HashMap();
                hashMap11.put("key_data_request", eVar.b.d());
                hashMap11.put("key_data_response", iVar.j());
                hashMap11.put("key_data_seq", eVar.h);
                f.c.i.b.a();
                iVar.f();
            }
        }
    }
}
