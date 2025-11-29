package com.zzz.ipfssdk;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.Charset;
import java.util.Map;
import java.util.Map.Entry;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ConcurrentSkipListSet;
import java.util.concurrent.LinkedBlockingDeque;
import org.eclipse.jetty.http.HttpMethods;

public class HttpUtil {
    private static HttpUtil instance;
    private BlockingQueue<HttpRunnable> msgQueue1 = new LinkedBlockingDeque();
    private BlockingQueue<HttpRunnable> msgQueue2 = new LinkedBlockingDeque();
    private ConcurrentSkipListSet<HttpRunnable> runnableSet = new ConcurrentSkipListSet();
    private Thread thr1 = new Thread(new Runnable() {
        public void run() {
            while (true) {
                try {
                    HttpRunnable httpRunnable = (HttpRunnable) HttpUtil.this.msgQueue1.take();
                    if (httpRunnable.checkRunning()) {
                        httpRunnable.run();
                    }
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        }
    });
    private Thread thr2;

    public boolean checkRunnable(HttpRunnable httpRunnable) {
        return true;
    }

    public static HttpUtil getInstance() {
        if (instance == null) {
            instance = new HttpUtil();
        }
        return instance;
    }

    public HttpUtil() {
        this.thr1.start();
        this.thr2 = new Thread(new Runnable() {
            public void run() {
                while (true) {
                    try {
                        HttpRunnable httpRunnable = (HttpRunnable) HttpUtil.this.msgQueue2.take();
                        if (httpRunnable.checkRunning()) {
                            httpRunnable.run();
                        }
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                }
            }
        });
        this.thr2.start();
    }

    public HttpRunnable postHttpRequestAsync(int i, String str, String str2, Map<String, String> map, String str3, IHttpUtilRespHandler iHttpUtilRespHandler) {
        HttpRunnable httpRunnable = new HttpRunnable(str, str2, map, str3, iHttpUtilRespHandler);
        if (i == 0) {
            this.msgQueue1.add(httpRunnable);
        } else {
            this.msgQueue2.add(httpRunnable);
        }
        return httpRunnable;
    }

    public void removeRequest(int i, HttpRunnable httpRunnable) {
        if (i == 0) {
            this.msgQueue1.remove(httpRunnable);
        } else {
            this.msgQueue2.remove(httpRunnable);
        }
    }

    public void postHttpRequestInSingleThread(String str, String str2, Map<String, String> map, String str3, IHttpUtilRespHandler iHttpUtilRespHandler) {
        new Thread(new HttpRunnable(str, str2, map, str3, iHttpUtilRespHandler)).start();
    }

    public String postHttpRequest(String str, String str2, Map<String, String> map, String str3) throws IOException {
        return postHttpRequest(str, str2, map, str3, 3000, 5000);
    }

    public String postHttpRequest(String str, String str2, Map<String, String> map, String str3, int i, int i2) throws IOException {
        BufferedReader bufferedReader = null;
        try {
            String stringBuffer;
            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
            try {
                httpURLConnection.setRequestMethod(str2);
                httpURLConnection.setConnectTimeout(i);
                httpURLConnection.setReadTimeout(i2);
                if (map != null) {
                    map = map.entrySet().iterator();
                    while (map.hasNext() != 0) {
                        Entry entry = (Entry) map.next();
                        httpURLConnection.setRequestProperty((String) entry.getKey(), (String) entry.getValue());
                    }
                }
                httpURLConnection.setDoInput(true);
                if (str2.equals(HttpMethods.POST) != null) {
                    httpURLConnection.setDoOutput(true);
                    str2 = httpURLConnection.getOutputStream();
                    if (str3 != null) {
                        try {
                            str2.write(str3.getBytes());
                        } catch (Map<String, String> map2) {
                            str3 = httpURLConnection;
                            str = str2;
                            str2 = map2;
                            map2 = null;
                            if (bufferedReader != null) {
                                try {
                                    bufferedReader.close();
                                } catch (int i3) {
                                    i3.printStackTrace();
                                }
                            }
                            if (str != null) {
                                try {
                                    str.close();
                                } catch (String str4) {
                                    str4.printStackTrace();
                                }
                            }
                            if (map2 != null) {
                                try {
                                    map2.close();
                                } catch (String str42) {
                                    str42.printStackTrace();
                                }
                            }
                            if (str3 != null) {
                                str3.disconnect();
                            }
                            throw str2;
                        }
                    }
                }
                str2 = null;
                map2 = httpURLConnection.getResponseCode();
                if (map2 != 200) {
                    if (map2 != 206) {
                        map2 = null;
                        str3 = map2;
                        if (str3 != null) {
                            try {
                                str3.close();
                            } catch (String str32) {
                                str32.printStackTrace();
                            }
                        }
                        if (str2 != null) {
                            try {
                                str2.close();
                            } catch (String str22) {
                                str22.printStackTrace();
                            }
                        }
                        if (map2 != null) {
                            try {
                                map2.close();
                            } catch (String str222) {
                                str222.printStackTrace();
                            }
                        }
                        if (httpURLConnection != null) {
                            httpURLConnection.disconnect();
                        }
                        return stringBuffer;
                    }
                }
                map2 = httpURLConnection.getInputStream();
                try {
                    str32 = new BufferedReader(new InputStreamReader(map2, "UTF-8"));
                } catch (String str322) {
                    String str5 = str322;
                    str322 = httpURLConnection;
                    str42 = str222;
                    str222 = str5;
                    if (bufferedReader != null) {
                        bufferedReader.close();
                    }
                    if (str42 != null) {
                        str42.close();
                    }
                    if (map2 != null) {
                        map2.close();
                    }
                    if (str322 != null) {
                        str322.disconnect();
                    }
                    throw str222;
                }
            } catch (Throwable th) {
                str222 = th;
                str322 = httpURLConnection;
                str42 = null;
                map2 = str42;
                if (bufferedReader != null) {
                    bufferedReader.close();
                }
                if (str42 != null) {
                    str42.close();
                }
                if (map2 != null) {
                    map2.close();
                }
                if (str322 != null) {
                    str322.disconnect();
                }
                throw str222;
            }
            try {
                i3 = new StringBuffer();
                while (true) {
                    i2 = str322.readLine();
                    if (i2 == 0) {
                        break;
                    }
                    i3.append(i2);
                    i3.append("\r\n");
                }
                stringBuffer = i3.toString();
                if (str322 != null) {
                    str322.close();
                }
                if (str222 != null) {
                    str222.close();
                }
                if (map2 != null) {
                    map2.close();
                }
                if (httpURLConnection != null) {
                    httpURLConnection.disconnect();
                }
                return stringBuffer;
            } catch (int i32) {
                bufferedReader = str322;
                str322 = httpURLConnection;
                str42 = str222;
                str222 = i32;
                if (bufferedReader != null) {
                    bufferedReader.close();
                }
                if (str42 != null) {
                    str42.close();
                }
                if (map2 != null) {
                    map2.close();
                }
                if (str322 != null) {
                    str322.disconnect();
                }
                throw str222;
            }
        } catch (Throwable th2) {
            str222 = th2;
            str42 = null;
            map2 = str42;
            str322 = map2;
            if (bufferedReader != null) {
                bufferedReader.close();
            }
            if (str42 != null) {
                str42.close();
            }
            if (map2 != null) {
                map2.close();
            }
            if (str322 != null) {
                str322.disconnect();
            }
            throw str222;
        }
    }

    public String byteBufferToString(ByteBuffer byteBuffer) {
        CharBuffer decode;
        try {
            decode = Charset.forName("UTF-8").newDecoder().decode(byteBuffer);
        } catch (CharacterCodingException e) {
            e.printStackTrace();
            decode = null;
        }
        byteBuffer.flip();
        return decode.toString();
    }
}
