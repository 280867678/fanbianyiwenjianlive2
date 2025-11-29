package com.gen.mh.webapp_extensions.unity;

import android.util.Base64;
import com.alipay.sdk.util.l;
import com.facebook.common.util.UriUtil;
import com.gen.mh.webapps.unity.Unity;
import com.gen.mh.webapps.unity.Unity.Method;
import com.gen.mh.webapps.unity.Unity.MethodCallback;
import com.gen.mh.webapps.utils.Logger;
import com.seven.movie.commonsdk.core.EventBusHub.RED;
import com.shuyu.gsyvideoplayer.model.PlayRecord;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class FileSystem extends Unity {
    Method createReadStream = new Method() {
        public void call(MethodCallback methodCallback, Object... objArr) {
            String str = "can not find the target path";
            String str2 = RED.MESSAGE;
            String str3 = "success";
            Boolean valueOf = Boolean.valueOf(false);
            File file = new File(FileSystem.this.getWebViewFragment().realPath(((ArrayList) objArr[0]).get(0).toString()));
            try {
                objArr = new FileInputStream(file);
                if (file.exists()) {
                    Unity anonymousClass1 = new ReadableStream() {
                        public Map inputData() {
                            try {
                                byte[] bArr = new byte[FileSystem.this.size];
                                int read = objArr.read(bArr, 0, FileSystem.this.size);
                                String str = UriUtil.LOCAL_CONTENT_SCHEME;
                                String str2 = "ret";
                                String str3 = "success";
                                Map hashMap;
                                if (read != -1) {
                                    String str4 = new String(bArr, 0, read);
                                    hashMap = new HashMap();
                                    hashMap.put(str3, Boolean.valueOf(true));
                                    hashMap.put(str2, Integer.valueOf(str4.length()));
                                    hashMap.put(str, Base64.encodeToString(str4.getBytes(), 0));
                                    return hashMap;
                                }
                                hashMap = new HashMap();
                                hashMap.put(str3, Boolean.valueOf(true));
                                hashMap.put(str2, Integer.valueOf(0));
                                hashMap.put(str, null);
                                complete();
                                return hashMap;
                            } catch (IOException e) {
                                e.printStackTrace();
                                return null;
                            }
                        }

                        public void complete() {
                            try {
                                objArr.close();
                            } catch (IOException e) {
                                e.printStackTrace();
                            }
                            Logger.i(PlayRecord.FLOW_TAG_COMPLETE);
                        }
                    };
                    anonymousClass1.setWebViewFragment(FileSystem.this.getWebViewFragment());
                    anonymousClass1.setExecutor(FileSystem.this.getExecutor());
                    anonymousClass1.onInitialize(null);
                    objArr = new HashMap();
                    objArr.put(str3, Boolean.valueOf(true));
                    objArr.put(l.c, anonymousClass1);
                    methodCallback.run(objArr);
                    return;
                }
                objArr = new HashMap();
                objArr.put(str3, valueOf);
                objArr.put(str2, str);
                methodCallback.run(objArr);
            } catch (Object[] objArr2) {
                objArr2.printStackTrace();
                objArr2 = new HashMap();
                objArr2.put(str3, valueOf);
                objArr2.put(str2, str);
                methodCallback.run(objArr2);
            }
        }
    };
    Method createWriteStream = new Method() {
        public void call(MethodCallback methodCallback, Object... objArr) {
            String str = "can not find the target path";
            String str2 = RED.MESSAGE;
            String str3 = "success";
            Boolean valueOf = Boolean.valueOf(false);
            File file = new File(FileSystem.this.getWebViewFragment().realPath(((ArrayList) objArr[0]).get(0).toString()));
            try {
                objArr = new FileOutputStream(file, true);
                if (file.exists()) {
                    Unity anonymousClass1 = new WritableStream() {
                        public int onWriteData(byte[] bArr) {
                            try {
                                objArr.write(bArr);
                                return bArr.length;
                            } catch (byte[] bArr2) {
                                bArr2.printStackTrace();
                                return -1;
                            }
                        }

                        public void onFinish() {
                            try {
                                objArr.close();
                            } catch (IOException e) {
                                e.printStackTrace();
                            }
                        }
                    };
                    anonymousClass1.setWebViewFragment(FileSystem.this.getWebViewFragment());
                    anonymousClass1.setExecutor(FileSystem.this.getExecutor());
                    anonymousClass1.onInitialize(null);
                    objArr = new HashMap();
                    objArr.put(str3, Boolean.valueOf(true));
                    objArr.put(l.c, anonymousClass1);
                    methodCallback.run(objArr);
                    return;
                }
                objArr = new HashMap();
                objArr.put(str3, valueOf);
                objArr.put(str2, str);
                methodCallback.run(objArr);
            } catch (Object[] objArr2) {
                objArr2.printStackTrace();
                objArr2 = new HashMap();
                objArr2.put(str3, valueOf);
                objArr2.put(str2, str);
                methodCallback.run(objArr2);
            }
        }
    };
    int size = 4096;

    public FileSystem() {
        registerMethod("createReadStream", this.createReadStream);
        registerMethod("createWriteStream", this.createWriteStream);
    }
}
