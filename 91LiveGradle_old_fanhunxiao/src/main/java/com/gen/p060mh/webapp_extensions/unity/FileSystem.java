package com.gen.p060mh.webapp_extensions.unity;

import android.util.Base64;
import com.gen.p060mh.webapps.unity.Unity;
import com.gen.p060mh.webapps.utils.Logger;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.gen.mh.webapp_extensions.unity.FileSystem */
public class FileSystem extends Unity {
    Unity.Method createReadStream = new Unity.Method() {
        /* class com.gen.p060mh.webapp_extensions.unity.FileSystem.C15551 */

        @Override // com.gen.p060mh.webapps.unity.Unity.Method
        public void call(Unity.MethodCallback methodCallback, Object... objArr) {
            File file = new File(FileSystem.this.getWebViewFragment().realPath(((ArrayList) objArr[0]).get(0).toString()));
            try {
                final FileInputStream fileInputStream = new FileInputStream(file);
                if (!file.exists()) {
                    HashMap hashMap = new HashMap();
                    hashMap.put("success", false);
                    hashMap.put("message", "can not find the target path");
                    methodCallback.run(hashMap);
                    return;
                }
                C15561 r3 = new ReadableStream() {
                    /* class com.gen.p060mh.webapp_extensions.unity.FileSystem.C15551.C15561 */

                    @Override // com.gen.p060mh.webapp_extensions.unity.ReadableStream
                    public Map inputData() {
                        try {
                            byte[] bArr = new byte[FileSystem.this.size];
                            int read = fileInputStream.read(bArr, 0, FileSystem.this.size);
                            if (read != -1) {
                                String str = new String(bArr, 0, read);
                                HashMap hashMap = new HashMap();
                                hashMap.put("success", true);
                                hashMap.put("ret", Integer.valueOf(str.length()));
                                hashMap.put("content", Base64.encodeToString(str.getBytes(), 0));
                                return hashMap;
                            }
                            HashMap hashMap2 = new HashMap();
                            hashMap2.put("success", true);
                            hashMap2.put("ret", 0);
                            hashMap2.put("content", null);
                            complete();
                            return hashMap2;
                        } catch (IOException e) {
                            e.printStackTrace();
                            return null;
                        }
                    }

                    @Override // com.gen.p060mh.webapp_extensions.unity.ReadableStream
                    public void complete() {
                        try {
                            fileInputStream.close();
                        } catch (IOException e) {
                            e.printStackTrace();
                        }
                        Logger.m1711i("complete");
                    }
                };
                r3.setWebViewFragment(FileSystem.this.getWebViewFragment());
                r3.setExecutor(FileSystem.this.getExecutor());
                r3.onInitialize(null);
                HashMap hashMap2 = new HashMap();
                hashMap2.put("success", true);
                hashMap2.put("result", r3);
                methodCallback.run(hashMap2);
            } catch (Exception e) {
                e.printStackTrace();
                HashMap hashMap3 = new HashMap();
                hashMap3.put("success", false);
                hashMap3.put("message", "can not find the target path");
                methodCallback.run(hashMap3);
            }
        }
    };
    Unity.Method createWriteStream = new Unity.Method() {
        /* class com.gen.p060mh.webapp_extensions.unity.FileSystem.C15572 */

        @Override // com.gen.p060mh.webapps.unity.Unity.Method
        public void call(Unity.MethodCallback methodCallback, Object... objArr) {
            File file = new File(FileSystem.this.getWebViewFragment().realPath(((ArrayList) objArr[0]).get(0).toString()));
            try {
                final FileOutputStream fileOutputStream = new FileOutputStream(file, true);
                if (!file.exists()) {
                    HashMap hashMap = new HashMap();
                    hashMap.put("success", false);
                    hashMap.put("message", "can not find the target path");
                    methodCallback.run(hashMap);
                    return;
                }
                C15581 r3 = new WritableStream() {
                    /* class com.gen.p060mh.webapp_extensions.unity.FileSystem.C15572.C15581 */

                    @Override // com.gen.p060mh.webapp_extensions.unity.WritableStream
                    public int onWriteData(byte[] bArr) {
                        try {
                            fileOutputStream.write(bArr);
                            return bArr.length;
                        } catch (IOException e) {
                            e.printStackTrace();
                            return -1;
                        }
                    }

                    @Override // com.gen.p060mh.webapp_extensions.unity.WritableStream
                    public void onFinish() {
                        try {
                            fileOutputStream.close();
                        } catch (IOException e) {
                            e.printStackTrace();
                        }
                    }
                };
                r3.setWebViewFragment(FileSystem.this.getWebViewFragment());
                r3.setExecutor(FileSystem.this.getExecutor());
                r3.onInitialize(null);
                HashMap hashMap2 = new HashMap();
                hashMap2.put("success", true);
                hashMap2.put("result", r3);
                methodCallback.run(hashMap2);
            } catch (Exception e) {
                e.printStackTrace();
                HashMap hashMap3 = new HashMap();
                hashMap3.put("success", false);
                hashMap3.put("message", "can not find the target path");
                methodCallback.run(hashMap3);
            }
        }
    };
    int size = 4096;

    public FileSystem() {
        registerMethod("createReadStream", this.createReadStream);
        registerMethod("createWriteStream", this.createWriteStream);
    }
}
