package com.tencent.smtt.sdk;

import android.annotation.TargetApi;
import android.content.Context;
import android.os.Build.VERSION;
import com.tencent.smtt.export.external.interfaces.IX5WebSettings;
import com.tencent.smtt.utils.i;

public class WebSettings {
    public static final int LOAD_CACHE_ELSE_NETWORK = 1;
    public static final int LOAD_CACHE_ONLY = 3;
    public static final int LOAD_DEFAULT = -1;
    public static final int LOAD_NORMAL = 0;
    public static final int LOAD_NO_CACHE = 2;
    private IX5WebSettings a;
    private android.webkit.WebSettings b;
    private boolean c;

    public enum LayoutAlgorithm {
        NORMAL,
        SINGLE_COLUMN,
        NARROW_COLUMNS
    }

    public enum PluginState {
        ON,
        ON_DEMAND,
        OFF
    }

    public enum RenderPriority {
        NORMAL,
        HIGH,
        LOW
    }

    public enum TextSize {
        SMALLEST(50),
        SMALLER(75),
        NORMAL(100),
        LARGER(125),
        LARGEST(150);
        
        int value;

        private TextSize(int i) {
            this.value = i;
        }
    }

    public enum ZoomDensity {
        FAR(150),
        MEDIUM(100),
        CLOSE(75);
        
        int value;

        private ZoomDensity(int i) {
            this.value = i;
        }
    }

    WebSettings(android.webkit.WebSettings webSettings) {
        this.a = null;
        this.b = null;
        this.c = false;
        this.a = null;
        this.b = webSettings;
        this.c = false;
    }

    WebSettings(IX5WebSettings iX5WebSettings) {
        this.a = null;
        this.b = null;
        this.c = false;
        this.a = iX5WebSettings;
        this.b = null;
        this.c = true;
    }

    @TargetApi(17)
    public static String getDefaultUserAgent(Context context) {
        if (w.a().b()) {
            return w.a().c().i(context);
        }
        String str = null;
        if (VERSION.SDK_INT < 17) {
            return null;
        }
        Object a = i.a(android.webkit.WebSettings.class, "getDefaultUserAgent", new Class[]{Context.class}, context);
        if (a != null) {
            str = (String) a;
        }
        return str;
    }

    @Deprecated
    public boolean enableSmoothTransition() {
        if (this.c) {
            IX5WebSettings iX5WebSettings = this.a;
            if (iX5WebSettings != null) {
                return iX5WebSettings.enableSmoothTransition();
            }
        }
        boolean z = false;
        if (!this.c) {
            Object obj = this.b;
            if (obj != null && VERSION.SDK_INT >= 11) {
                obj = i.a(obj, "enableSmoothTransition");
                if (obj != null) {
                    z = ((Boolean) obj).booleanValue();
                }
            }
        }
        return z;
    }

    @TargetApi(11)
    public boolean getAllowContentAccess() {
        if (this.c) {
            IX5WebSettings iX5WebSettings = this.a;
            if (iX5WebSettings != null) {
                return iX5WebSettings.getAllowContentAccess();
            }
        }
        boolean z = false;
        if (!this.c) {
            Object obj = this.b;
            if (obj != null && VERSION.SDK_INT >= 11) {
                obj = i.a(obj, "getAllowContentAccess");
                if (obj != null) {
                    z = ((Boolean) obj).booleanValue();
                }
            }
        }
        return z;
    }

    @TargetApi(3)
    public boolean getAllowFileAccess() {
        if (this.c) {
            IX5WebSettings iX5WebSettings = this.a;
            if (iX5WebSettings != null) {
                return iX5WebSettings.getAllowFileAccess();
            }
        }
        if (!this.c) {
            android.webkit.WebSettings webSettings = this.b;
            if (webSettings != null) {
                return webSettings.getAllowFileAccess();
            }
        }
        return false;
    }

    public synchronized boolean getBlockNetworkImage() {
        if (this.c && this.a != null) {
            return this.a.getBlockNetworkImage();
        } else if (this.c || this.b == null) {
            return false;
        } else {
            return this.b.getBlockNetworkImage();
        }
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    @android.annotation.TargetApi(8)
    public synchronized boolean getBlockNetworkLoads() {
        /*
        r3 = this;
        monitor-enter(r3);
        r0 = r3.c;	 Catch:{ all -> 0x002c }
        if (r0 == 0) goto L_0x0011;
    L_0x0005:
        r0 = r3.a;	 Catch:{ all -> 0x002c }
        if (r0 == 0) goto L_0x0011;
    L_0x0009:
        r0 = r3.a;	 Catch:{ all -> 0x002c }
        r0 = r0.getBlockNetworkLoads();	 Catch:{ all -> 0x002c }
        monitor-exit(r3);
        return r0;
    L_0x0011:
        r0 = r3.c;	 Catch:{ all -> 0x002c }
        r1 = 0;
        if (r0 != 0) goto L_0x002a;
    L_0x0016:
        r0 = r3.b;	 Catch:{ all -> 0x002c }
        if (r0 == 0) goto L_0x002a;
    L_0x001a:
        r0 = android.os.Build.VERSION.SDK_INT;	 Catch:{ all -> 0x002c }
        r2 = 8;
        if (r0 < r2) goto L_0x0028;
    L_0x0020:
        r0 = r3.b;	 Catch:{ all -> 0x002c }
        r0 = r0.getBlockNetworkLoads();	 Catch:{ all -> 0x002c }
        monitor-exit(r3);
        return r0;
    L_0x0028:
        monitor-exit(r3);
        return r1;
    L_0x002a:
        monitor-exit(r3);
        return r1;
    L_0x002c:
        r0 = move-exception;
        monitor-exit(r3);
        throw r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.WebSettings.getBlockNetworkLoads():boolean");
    }

    @TargetApi(3)
    public boolean getBuiltInZoomControls() {
        if (this.c) {
            IX5WebSettings iX5WebSettings = this.a;
            if (iX5WebSettings != null) {
                return iX5WebSettings.getBuiltInZoomControls();
            }
        }
        if (!this.c) {
            android.webkit.WebSettings webSettings = this.b;
            if (webSettings != null) {
                return webSettings.getBuiltInZoomControls();
            }
        }
        return false;
    }

    public int getCacheMode() {
        if (this.c) {
            IX5WebSettings iX5WebSettings = this.a;
            if (iX5WebSettings != null) {
                return iX5WebSettings.getCacheMode();
            }
        }
        if (!this.c) {
            android.webkit.WebSettings webSettings = this.b;
            if (webSettings != null) {
                return webSettings.getCacheMode();
            }
        }
        return 0;
    }

    public synchronized String getCursiveFontFamily() {
        if (this.c && this.a != null) {
            return this.a.getCursiveFontFamily();
        } else if (this.c || this.b == null) {
            return "";
        } else {
            return this.b.getCursiveFontFamily();
        }
    }

    @TargetApi(5)
    public synchronized boolean getDatabaseEnabled() {
        if (this.c && this.a != null) {
            return this.a.getDatabaseEnabled();
        } else if (this.c || this.b == null) {
            return false;
        } else {
            return this.b.getDatabaseEnabled();
        }
    }

    @TargetApi(5)
    @Deprecated
    public synchronized String getDatabasePath() {
        if (this.c && this.a != null) {
            return this.a.getDatabasePath();
        } else if (this.c || this.b == null) {
            return "";
        } else {
            return this.b.getDatabasePath();
        }
    }

    public synchronized int getDefaultFixedFontSize() {
        if (this.c && this.a != null) {
            return this.a.getDefaultFixedFontSize();
        } else if (this.c || this.b == null) {
            return 0;
        } else {
            return this.b.getDefaultFixedFontSize();
        }
    }

    public synchronized int getDefaultFontSize() {
        if (this.c && this.a != null) {
            return this.a.getDefaultFontSize();
        } else if (this.c || this.b == null) {
            return 0;
        } else {
            return this.b.getDefaultFontSize();
        }
    }

    public synchronized String getDefaultTextEncodingName() {
        if (this.c && this.a != null) {
            return this.a.getDefaultTextEncodingName();
        } else if (this.c || this.b == null) {
            return "";
        } else {
            return this.b.getDefaultTextEncodingName();
        }
    }

    @TargetApi(7)
    @Deprecated
    public ZoomDensity getDefaultZoom() {
        if (this.c) {
            IX5WebSettings iX5WebSettings = this.a;
            if (iX5WebSettings != null) {
                String name = iX5WebSettings.getDefaultZoom().name();
                return ZoomDensity.valueOf(name);
            }
        }
        if (!this.c) {
            android.webkit.WebSettings webSettings = this.b;
            if (webSettings != null) {
                name = webSettings.getDefaultZoom().name();
                return ZoomDensity.valueOf(name);
            }
        }
        return null;
    }

    @TargetApi(11)
    public boolean getDisplayZoomControls() {
        if (this.c) {
            IX5WebSettings iX5WebSettings = this.a;
            if (iX5WebSettings != null) {
                return iX5WebSettings.getDisplayZoomControls();
            }
        }
        boolean z = false;
        if (!this.c) {
            Object obj = this.b;
            if (obj != null && VERSION.SDK_INT >= 11) {
                obj = i.a(obj, "getDisplayZoomControls");
                if (obj != null) {
                    z = ((Boolean) obj).booleanValue();
                }
            }
        }
        return z;
    }

    @TargetApi(7)
    public synchronized boolean getDomStorageEnabled() {
        if (this.c && this.a != null) {
            return this.a.getDomStorageEnabled();
        } else if (this.c || this.b == null) {
            return false;
        } else {
            return this.b.getDomStorageEnabled();
        }
    }

    public synchronized String getFantasyFontFamily() {
        if (this.c && this.a != null) {
            return this.a.getFantasyFontFamily();
        } else if (this.c || this.b == null) {
            return "";
        } else {
            return this.b.getFantasyFontFamily();
        }
    }

    public synchronized String getFixedFontFamily() {
        if (this.c && this.a != null) {
            return this.a.getFixedFontFamily();
        } else if (this.c || this.b == null) {
            return "";
        } else {
            return this.b.getFixedFontFamily();
        }
    }

    public synchronized boolean getJavaScriptCanOpenWindowsAutomatically() {
        if (this.c && this.a != null) {
            return this.a.getJavaScriptCanOpenWindowsAutomatically();
        } else if (this.c || this.b == null) {
            return false;
        } else {
            return this.b.getJavaScriptCanOpenWindowsAutomatically();
        }
    }

    public synchronized boolean getJavaScriptEnabled() {
        if (this.c && this.a != null) {
            return this.a.getJavaScriptEnabled();
        } else if (this.c || this.b == null) {
            return false;
        } else {
            return this.b.getJavaScriptEnabled();
        }
    }

    public synchronized LayoutAlgorithm getLayoutAlgorithm() {
        if (this.c && this.a != null) {
            return LayoutAlgorithm.valueOf(this.a.getLayoutAlgorithm().name());
        } else if (this.c || this.b == null) {
            return null;
        } else {
            return LayoutAlgorithm.valueOf(this.b.getLayoutAlgorithm().name());
        }
    }

    @Deprecated
    public boolean getLightTouchEnabled() {
        if (this.c) {
            IX5WebSettings iX5WebSettings = this.a;
            if (iX5WebSettings != null) {
                return iX5WebSettings.getLightTouchEnabled();
            }
        }
        if (!this.c) {
            android.webkit.WebSettings webSettings = this.b;
            if (webSettings != null) {
                return webSettings.getLightTouchEnabled();
            }
        }
        return false;
    }

    @TargetApi(7)
    public boolean getLoadWithOverviewMode() {
        if (this.c) {
            IX5WebSettings iX5WebSettings = this.a;
            if (iX5WebSettings != null) {
                return iX5WebSettings.getLoadWithOverviewMode();
            }
        }
        if (!this.c) {
            android.webkit.WebSettings webSettings = this.b;
            if (webSettings != null) {
                return webSettings.getLoadWithOverviewMode();
            }
        }
        return false;
    }

    public synchronized boolean getLoadsImagesAutomatically() {
        if (this.c && this.a != null) {
            return this.a.getLoadsImagesAutomatically();
        } else if (this.c || this.b == null) {
            return false;
        } else {
            return this.b.getLoadsImagesAutomatically();
        }
    }

    @TargetApi(17)
    public boolean getMediaPlaybackRequiresUserGesture() {
        if (this.c) {
            IX5WebSettings iX5WebSettings = this.a;
            if (iX5WebSettings != null) {
                return iX5WebSettings.getMediaPlaybackRequiresUserGesture();
            }
        }
        boolean z = false;
        if (!this.c) {
            Object obj = this.b;
            if (obj != null) {
                if (VERSION.SDK_INT < 17) {
                    return false;
                }
                obj = i.a(obj, "getMediaPlaybackRequiresUserGesture");
                if (obj != null) {
                    z = ((Boolean) obj).booleanValue();
                }
            }
        }
        return z;
    }

    public synchronized int getMinimumFontSize() {
        if (this.c && this.a != null) {
            return this.a.getMinimumFontSize();
        } else if (this.c || this.b == null) {
            return 0;
        } else {
            return this.b.getMinimumFontSize();
        }
    }

    public synchronized int getMinimumLogicalFontSize() {
        if (this.c && this.a != null) {
            return this.a.getMinimumLogicalFontSize();
        } else if (this.c || this.b == null) {
            return 0;
        } else {
            return this.b.getMinimumLogicalFontSize();
        }
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public synchronized int getMixedContentMode() {
        /*
        r5 = this;
        monitor-enter(r5);
        r0 = r5.c;	 Catch:{ all -> 0x0038 }
        r1 = -1;
        if (r0 == 0) goto L_0x0018;
    L_0x0006:
        r0 = r5.a;	 Catch:{ all -> 0x0038 }
        if (r0 == 0) goto L_0x0018;
    L_0x000a:
        r0 = r5.a;	 Catch:{ all -> 0x0012 }
        r0 = r0.getMixedContentMode();	 Catch:{ all -> 0x0012 }
        monitor-exit(r5);
        return r0;
    L_0x0012:
        r0 = move-exception;
        r0.printStackTrace();	 Catch:{ all -> 0x0038 }
        monitor-exit(r5);
        return r1;
    L_0x0018:
        r0 = android.os.Build.VERSION.SDK_INT;	 Catch:{ all -> 0x0038 }
        r2 = 21;
        if (r0 >= r2) goto L_0x0020;
    L_0x001e:
        monitor-exit(r5);
        return r1;
    L_0x0020:
        r0 = r5.b;	 Catch:{ all -> 0x0038 }
        r2 = "getMixedContentMode";
        r3 = 0;
        r4 = new java.lang.Class[r3];	 Catch:{ all -> 0x0038 }
        r3 = new java.lang.Object[r3];	 Catch:{ all -> 0x0038 }
        r0 = com.tencent.smtt.utils.i.a(r0, r2, r4, r3);	 Catch:{ all -> 0x0038 }
        if (r0 != 0) goto L_0x0030;
    L_0x002f:
        goto L_0x0036;
    L_0x0030:
        r0 = (java.lang.Integer) r0;	 Catch:{ all -> 0x0038 }
        r1 = r0.intValue();	 Catch:{ all -> 0x0038 }
    L_0x0036:
        monitor-exit(r5);
        return r1;
    L_0x0038:
        r0 = move-exception;
        monitor-exit(r5);
        throw r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.WebSettings.getMixedContentMode():int");
    }

    @Deprecated
    public boolean getNavDump() {
        if (this.c) {
            IX5WebSettings iX5WebSettings = this.a;
            if (iX5WebSettings != null) {
                return iX5WebSettings.getNavDump();
            }
        }
        boolean z = false;
        if (!this.c) {
            Object obj = this.b;
            if (obj != null) {
                obj = i.a(obj, "getNavDump");
                if (obj != null) {
                    z = ((Boolean) obj).booleanValue();
                }
            }
        }
        return z;
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    @android.annotation.TargetApi(8)
    @java.lang.Deprecated
    public synchronized com.tencent.smtt.sdk.WebSettings.PluginState getPluginState() {
        /*
        r3 = this;
        monitor-enter(r3);
        r0 = r3.c;	 Catch:{ all -> 0x0044 }
        if (r0 == 0) goto L_0x0019;
    L_0x0005:
        r0 = r3.a;	 Catch:{ all -> 0x0044 }
        if (r0 == 0) goto L_0x0019;
    L_0x0009:
        r0 = r3.a;	 Catch:{ all -> 0x0044 }
        r0 = r0.getPluginState();	 Catch:{ all -> 0x0044 }
        r0 = r0.name();	 Catch:{ all -> 0x0044 }
        r0 = com.tencent.smtt.sdk.WebSettings.PluginState.valueOf(r0);	 Catch:{ all -> 0x0044 }
        monitor-exit(r3);
        return r0;
    L_0x0019:
        r0 = r3.c;	 Catch:{ all -> 0x0044 }
        r1 = 0;
        if (r0 != 0) goto L_0x0042;
    L_0x001e:
        r0 = r3.b;	 Catch:{ all -> 0x0044 }
        if (r0 == 0) goto L_0x0042;
    L_0x0022:
        r0 = android.os.Build.VERSION.SDK_INT;	 Catch:{ all -> 0x0044 }
        r2 = 8;
        if (r0 < r2) goto L_0x0040;
    L_0x0028:
        r0 = r3.b;	 Catch:{ all -> 0x0044 }
        r2 = "getPluginState";
        r0 = com.tencent.smtt.utils.i.a(r0, r2);	 Catch:{ all -> 0x0044 }
        if (r0 != 0) goto L_0x0034;
    L_0x0032:
        monitor-exit(r3);
        return r1;
    L_0x0034:
        r0 = (android.webkit.WebSettings.PluginState) r0;	 Catch:{ all -> 0x0044 }
        r0 = r0.name();	 Catch:{ all -> 0x0044 }
        r0 = com.tencent.smtt.sdk.WebSettings.PluginState.valueOf(r0);	 Catch:{ all -> 0x0044 }
        monitor-exit(r3);
        return r0;
    L_0x0040:
        monitor-exit(r3);
        return r1;
    L_0x0042:
        monitor-exit(r3);
        return r1;
    L_0x0044:
        r0 = move-exception;
        monitor-exit(r3);
        throw r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.WebSettings.getPluginState():com.tencent.smtt.sdk.WebSettings$PluginState");
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    @android.annotation.TargetApi(8)
    @java.lang.Deprecated
    public synchronized boolean getPluginsEnabled() {
        /*
        r3 = this;
        monitor-enter(r3);
        r0 = r3.c;	 Catch:{ all -> 0x004a }
        if (r0 == 0) goto L_0x0011;
    L_0x0005:
        r0 = r3.a;	 Catch:{ all -> 0x004a }
        if (r0 == 0) goto L_0x0011;
    L_0x0009:
        r0 = r3.a;	 Catch:{ all -> 0x004a }
        r0 = r0.getPluginsEnabled();	 Catch:{ all -> 0x004a }
        monitor-exit(r3);
        return r0;
    L_0x0011:
        r0 = r3.c;	 Catch:{ all -> 0x004a }
        r1 = 0;
        if (r0 != 0) goto L_0x0048;
    L_0x0016:
        r0 = r3.b;	 Catch:{ all -> 0x004a }
        if (r0 == 0) goto L_0x0048;
    L_0x001a:
        r0 = android.os.Build.VERSION.SDK_INT;	 Catch:{ all -> 0x004a }
        r2 = 17;
        if (r0 > r2) goto L_0x0033;
    L_0x0020:
        r0 = r3.b;	 Catch:{ all -> 0x004a }
        r2 = "getPluginsEnabled";
        r0 = com.tencent.smtt.utils.i.a(r0, r2);	 Catch:{ all -> 0x004a }
        if (r0 != 0) goto L_0x002b;
    L_0x002a:
        goto L_0x0031;
    L_0x002b:
        r0 = (java.lang.Boolean) r0;	 Catch:{ all -> 0x004a }
        r1 = r0.booleanValue();	 Catch:{ all -> 0x004a }
    L_0x0031:
        monitor-exit(r3);
        return r1;
    L_0x0033:
        r0 = android.os.Build.VERSION.SDK_INT;	 Catch:{ all -> 0x004a }
        r2 = 18;
        if (r0 != r2) goto L_0x0046;
    L_0x0039:
        r0 = r3.b;	 Catch:{ all -> 0x004a }
        r0 = r0.getPluginState();	 Catch:{ all -> 0x004a }
        r2 = android.webkit.WebSettings.PluginState.ON;	 Catch:{ all -> 0x004a }
        if (r2 != r0) goto L_0x0044;
    L_0x0043:
        r1 = 1;
    L_0x0044:
        monitor-exit(r3);
        return r1;
    L_0x0046:
        monitor-exit(r3);
        return r1;
    L_0x0048:
        monitor-exit(r3);
        return r1;
    L_0x004a:
        r0 = move-exception;
        monitor-exit(r3);
        throw r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.WebSettings.getPluginsEnabled():boolean");
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    @java.lang.Deprecated
    public synchronized java.lang.String getPluginsPath() {
        /*
        r2 = this;
        monitor-enter(r2);
        r0 = r2.c;	 Catch:{ all -> 0x0037 }
        if (r0 == 0) goto L_0x0011;
    L_0x0005:
        r0 = r2.a;	 Catch:{ all -> 0x0037 }
        if (r0 == 0) goto L_0x0011;
    L_0x0009:
        r0 = r2.a;	 Catch:{ all -> 0x0037 }
        r0 = r0.getPluginsPath();	 Catch:{ all -> 0x0037 }
        monitor-exit(r2);
        return r0;
    L_0x0011:
        r0 = r2.c;	 Catch:{ all -> 0x0037 }
        if (r0 != 0) goto L_0x0033;
    L_0x0015:
        r0 = r2.b;	 Catch:{ all -> 0x0037 }
        if (r0 == 0) goto L_0x0033;
    L_0x0019:
        r0 = android.os.Build.VERSION.SDK_INT;	 Catch:{ all -> 0x0037 }
        r1 = 17;
        if (r0 > r1) goto L_0x002f;
    L_0x001f:
        r0 = r2.b;	 Catch:{ all -> 0x0037 }
        r1 = "getPluginsPath";
        r0 = com.tencent.smtt.utils.i.a(r0, r1);	 Catch:{ all -> 0x0037 }
        if (r0 != 0) goto L_0x002b;
    L_0x0029:
        r0 = 0;
        goto L_0x002d;
    L_0x002b:
        r0 = (java.lang.String) r0;	 Catch:{ all -> 0x0037 }
    L_0x002d:
        monitor-exit(r2);
        return r0;
    L_0x002f:
        r0 = "";
        monitor-exit(r2);
        return r0;
    L_0x0033:
        r0 = "";
        monitor-exit(r2);
        return r0;
    L_0x0037:
        r0 = move-exception;
        monitor-exit(r2);
        throw r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.WebSettings.getPluginsPath():java.lang.String");
    }

    public boolean getSafeBrowsingEnabled() {
        if (!this.c) {
            android.webkit.WebSettings webSettings = this.b;
            if (webSettings != null) {
                if (VERSION.SDK_INT >= 26) {
                    return webSettings.getSafeBrowsingEnabled();
                }
                return false;
            }
        }
        if (this.c) {
            IX5WebSettings iX5WebSettings = this.a;
            if (iX5WebSettings != null) {
                try {
                    return iX5WebSettings.getSafeBrowsingEnabled();
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }
        }
        return false;
    }

    public synchronized String getSansSerifFontFamily() {
        if (this.c && this.a != null) {
            return this.a.getSansSerifFontFamily();
        } else if (this.c || this.b == null) {
            return "";
        } else {
            return this.b.getSansSerifFontFamily();
        }
    }

    @Deprecated
    public boolean getSaveFormData() {
        if (this.c) {
            IX5WebSettings iX5WebSettings = this.a;
            if (iX5WebSettings != null) {
                return iX5WebSettings.getSaveFormData();
            }
        }
        if (!this.c) {
            android.webkit.WebSettings webSettings = this.b;
            if (webSettings != null) {
                return webSettings.getSaveFormData();
            }
        }
        return false;
    }

    @Deprecated
    public boolean getSavePassword() {
        if (this.c) {
            IX5WebSettings iX5WebSettings = this.a;
            if (iX5WebSettings != null) {
                return iX5WebSettings.getSavePassword();
            }
        }
        if (!this.c) {
            android.webkit.WebSettings webSettings = this.b;
            if (webSettings != null) {
                return webSettings.getSavePassword();
            }
        }
        return false;
    }

    public synchronized String getSerifFontFamily() {
        if (this.c && this.a != null) {
            return this.a.getSerifFontFamily();
        } else if (this.c || this.b == null) {
            return "";
        } else {
            return this.b.getSerifFontFamily();
        }
    }

    public synchronized String getStandardFontFamily() {
        if (this.c && this.a != null) {
            return this.a.getStandardFontFamily();
        } else if (this.c || this.b == null) {
            return "";
        } else {
            return this.b.getStandardFontFamily();
        }
    }

    @Deprecated
    public TextSize getTextSize() {
        if (this.c) {
            IX5WebSettings iX5WebSettings = this.a;
            if (iX5WebSettings != null) {
                String name = iX5WebSettings.getTextSize().name();
                return TextSize.valueOf(name);
            }
        }
        if (!this.c) {
            android.webkit.WebSettings webSettings = this.b;
            if (webSettings != null) {
                name = webSettings.getTextSize().name();
                return TextSize.valueOf(name);
            }
        }
        return null;
    }

    @android.annotation.TargetApi(14)
    public synchronized int getTextZoom() {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r3 = this;
        monitor-enter(r3);
        r0 = r3.c;	 Catch:{ all -> 0x003f }
        if (r0 == 0) goto L_0x0011;	 Catch:{ all -> 0x003f }
    L_0x0005:
        r0 = r3.a;	 Catch:{ all -> 0x003f }
        if (r0 == 0) goto L_0x0011;	 Catch:{ all -> 0x003f }
    L_0x0009:
        r0 = r3.a;	 Catch:{ all -> 0x003f }
        r0 = r0.getTextZoom();	 Catch:{ all -> 0x003f }
        monitor-exit(r3);
        return r0;
    L_0x0011:
        r0 = r3.c;	 Catch:{ all -> 0x003f }
        r1 = 0;	 Catch:{ all -> 0x003f }
        if (r0 != 0) goto L_0x003d;	 Catch:{ all -> 0x003f }
    L_0x0016:
        r0 = r3.b;	 Catch:{ all -> 0x003f }
        if (r0 == 0) goto L_0x003d;	 Catch:{ all -> 0x003f }
    L_0x001a:
        r0 = android.os.Build.VERSION.SDK_INT;	 Catch:{ all -> 0x003f }
        r2 = 14;
        if (r0 >= r2) goto L_0x0022;
    L_0x0020:
        monitor-exit(r3);
        return r1;
    L_0x0022:
        r0 = r3.b;	 Catch:{ Exception -> 0x002a }
        r0 = r0.getTextZoom();	 Catch:{ Exception -> 0x002a }
        monitor-exit(r3);
        return r0;
    L_0x002a:
        r0 = r3.b;	 Catch:{ all -> 0x003f }
        r2 = "getTextZoom";	 Catch:{ all -> 0x003f }
        r0 = com.tencent.smtt.utils.i.a(r0, r2);	 Catch:{ all -> 0x003f }
        if (r0 != 0) goto L_0x0035;	 Catch:{ all -> 0x003f }
    L_0x0034:
        goto L_0x003b;	 Catch:{ all -> 0x003f }
    L_0x0035:
        r0 = (java.lang.Integer) r0;	 Catch:{ all -> 0x003f }
        r1 = r0.intValue();	 Catch:{ all -> 0x003f }
    L_0x003b:
        monitor-exit(r3);
        return r1;
    L_0x003d:
        monitor-exit(r3);
        return r1;
    L_0x003f:
        r0 = move-exception;
        monitor-exit(r3);
        throw r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.WebSettings.getTextZoom():int");
    }

    @Deprecated
    public boolean getUseWebViewBackgroundForOverscrollBackground() {
        if (this.c) {
            IX5WebSettings iX5WebSettings = this.a;
            if (iX5WebSettings != null) {
                return iX5WebSettings.getUseWebViewBackgroundForOverscrollBackground();
            }
        }
        boolean z = false;
        if (!this.c) {
            Object obj = this.b;
            if (obj != null) {
                obj = i.a(obj, "getUseWebViewBackgroundForOverscrollBackground");
                if (obj != null) {
                    z = ((Boolean) obj).booleanValue();
                }
            }
        }
        return z;
    }

    public synchronized boolean getUseWideViewPort() {
        if (this.c && this.a != null) {
            return this.a.getUseWideViewPort();
        } else if (this.c || this.b == null) {
            return false;
        } else {
            return this.b.getUseWideViewPort();
        }
    }

    @TargetApi(3)
    public String getUserAgentString() {
        if (this.c) {
            IX5WebSettings iX5WebSettings = this.a;
            if (iX5WebSettings != null) {
                return iX5WebSettings.getUserAgentString();
            }
        }
        if (!this.c) {
            android.webkit.WebSettings webSettings = this.b;
            if (webSettings != null) {
                return webSettings.getUserAgentString();
            }
        }
        return "";
    }

    @TargetApi(11)
    public void setAllowContentAccess(boolean z) {
        if (this.c) {
            IX5WebSettings iX5WebSettings = this.a;
            if (iX5WebSettings != null) {
                iX5WebSettings.setAllowContentAccess(z);
            }
        }
        if (!this.c) {
            Object obj = this.b;
            if (obj != null && VERSION.SDK_INT >= 11) {
                i.a(obj, "setAllowContentAccess", new Class[]{Boolean.TYPE}, Boolean.valueOf(z));
            }
        }
    }

    @TargetApi(3)
    public void setAllowFileAccess(boolean z) {
        if (this.c) {
            IX5WebSettings iX5WebSettings = this.a;
            if (iX5WebSettings != null) {
                iX5WebSettings.setAllowFileAccess(z);
                return;
            }
        }
        if (!this.c) {
            android.webkit.WebSettings webSettings = this.b;
            if (webSettings != null) {
                webSettings.setAllowFileAccess(z);
            }
        }
    }

    @TargetApi(16)
    public void setAllowFileAccessFromFileURLs(boolean z) {
        if (this.c) {
            IX5WebSettings iX5WebSettings = this.a;
            if (iX5WebSettings != null) {
                iX5WebSettings.setAllowFileAccessFromFileURLs(z);
                return;
            }
        }
        if (!this.c) {
            Object obj = this.b;
            if (obj != null) {
                i.a(obj, "setAllowFileAccessFromFileURLs", new Class[]{Boolean.TYPE}, Boolean.valueOf(z));
            }
        }
    }

    @TargetApi(16)
    public void setAllowUniversalAccessFromFileURLs(boolean z) {
        if (this.c) {
            IX5WebSettings iX5WebSettings = this.a;
            if (iX5WebSettings != null) {
                iX5WebSettings.setAllowUniversalAccessFromFileURLs(z);
                return;
            }
        }
        if (!this.c) {
            Object obj = this.b;
            if (obj != null) {
                i.a(obj, "setAllowUniversalAccessFromFileURLs", new Class[]{Boolean.TYPE}, Boolean.valueOf(z));
            }
        }
    }

    @TargetApi(7)
    public void setAppCacheEnabled(boolean z) {
        if (this.c) {
            IX5WebSettings iX5WebSettings = this.a;
            if (iX5WebSettings != null) {
                iX5WebSettings.setAppCacheEnabled(z);
                return;
            }
        }
        if (!this.c) {
            android.webkit.WebSettings webSettings = this.b;
            if (webSettings != null) {
                webSettings.setAppCacheEnabled(z);
            }
        }
    }

    @TargetApi(7)
    @Deprecated
    public void setAppCacheMaxSize(long j) {
        if (this.c) {
            IX5WebSettings iX5WebSettings = this.a;
            if (iX5WebSettings != null) {
                iX5WebSettings.setAppCacheMaxSize(j);
                return;
            }
        }
        if (!this.c) {
            android.webkit.WebSettings webSettings = this.b;
            if (webSettings != null) {
                webSettings.setAppCacheMaxSize(j);
            }
        }
    }

    @TargetApi(7)
    public void setAppCachePath(String str) {
        if (this.c) {
            IX5WebSettings iX5WebSettings = this.a;
            if (iX5WebSettings != null) {
                iX5WebSettings.setAppCachePath(str);
                return;
            }
        }
        if (!this.c) {
            android.webkit.WebSettings webSettings = this.b;
            if (webSettings != null) {
                webSettings.setAppCachePath(str);
            }
        }
    }

    public void setBlockNetworkImage(boolean z) {
        if (this.c) {
            IX5WebSettings iX5WebSettings = this.a;
            if (iX5WebSettings != null) {
                iX5WebSettings.setBlockNetworkImage(z);
                return;
            }
        }
        if (!this.c) {
            android.webkit.WebSettings webSettings = this.b;
            if (webSettings != null) {
                webSettings.setBlockNetworkImage(z);
            }
        }
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    @android.annotation.TargetApi(8)
    public synchronized void setBlockNetworkLoads(boolean r3) {
        /*
        r2 = this;
        monitor-enter(r2);
        r0 = r2.c;	 Catch:{ all -> 0x0026 }
        if (r0 == 0) goto L_0x000f;
    L_0x0005:
        r0 = r2.a;	 Catch:{ all -> 0x0026 }
        if (r0 == 0) goto L_0x000f;
    L_0x0009:
        r0 = r2.a;	 Catch:{ all -> 0x0026 }
        r0.setBlockNetworkLoads(r3);	 Catch:{ all -> 0x0026 }
        goto L_0x0022;
    L_0x000f:
        r0 = r2.c;	 Catch:{ all -> 0x0026 }
        if (r0 != 0) goto L_0x0024;
    L_0x0013:
        r0 = r2.b;	 Catch:{ all -> 0x0026 }
        if (r0 == 0) goto L_0x0024;
    L_0x0017:
        r0 = android.os.Build.VERSION.SDK_INT;	 Catch:{ all -> 0x0026 }
        r1 = 8;
        if (r0 < r1) goto L_0x0022;
    L_0x001d:
        r0 = r2.b;	 Catch:{ all -> 0x0026 }
        r0.setBlockNetworkLoads(r3);	 Catch:{ all -> 0x0026 }
    L_0x0022:
        monitor-exit(r2);
        return;
    L_0x0024:
        monitor-exit(r2);
        return;
    L_0x0026:
        r3 = move-exception;
        monitor-exit(r2);
        throw r3;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.WebSettings.setBlockNetworkLoads(boolean):void");
    }

    @TargetApi(3)
    public void setBuiltInZoomControls(boolean z) {
        if (this.c) {
            IX5WebSettings iX5WebSettings = this.a;
            if (iX5WebSettings != null) {
                iX5WebSettings.setBuiltInZoomControls(z);
                return;
            }
        }
        if (!this.c) {
            android.webkit.WebSettings webSettings = this.b;
            if (webSettings != null) {
                webSettings.setBuiltInZoomControls(z);
            }
        }
    }

    public void setCacheMode(int i) {
        if (this.c) {
            IX5WebSettings iX5WebSettings = this.a;
            if (iX5WebSettings != null) {
                iX5WebSettings.setCacheMode(i);
                return;
            }
        }
        if (!this.c) {
            android.webkit.WebSettings webSettings = this.b;
            if (webSettings != null) {
                webSettings.setCacheMode(i);
            }
        }
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public synchronized void setCursiveFontFamily(java.lang.String r2) {
        /*
        r1 = this;
        monitor-enter(r1);
        r0 = r1.c;	 Catch:{ all -> 0x0020 }
        if (r0 == 0) goto L_0x000f;
    L_0x0005:
        r0 = r1.a;	 Catch:{ all -> 0x0020 }
        if (r0 == 0) goto L_0x000f;
    L_0x0009:
        r0 = r1.a;	 Catch:{ all -> 0x0020 }
        r0.setCursiveFontFamily(r2);	 Catch:{ all -> 0x0020 }
        goto L_0x001c;
    L_0x000f:
        r0 = r1.c;	 Catch:{ all -> 0x0020 }
        if (r0 != 0) goto L_0x001e;
    L_0x0013:
        r0 = r1.b;	 Catch:{ all -> 0x0020 }
        if (r0 == 0) goto L_0x001e;
    L_0x0017:
        r0 = r1.b;	 Catch:{ all -> 0x0020 }
        r0.setCursiveFontFamily(r2);	 Catch:{ all -> 0x0020 }
    L_0x001c:
        monitor-exit(r1);
        return;
    L_0x001e:
        monitor-exit(r1);
        return;
    L_0x0020:
        r2 = move-exception;
        monitor-exit(r1);
        throw r2;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.WebSettings.setCursiveFontFamily(java.lang.String):void");
    }

    @TargetApi(5)
    public void setDatabaseEnabled(boolean z) {
        if (this.c) {
            IX5WebSettings iX5WebSettings = this.a;
            if (iX5WebSettings != null) {
                iX5WebSettings.setDatabaseEnabled(z);
                return;
            }
        }
        if (!this.c) {
            android.webkit.WebSettings webSettings = this.b;
            if (webSettings != null) {
                webSettings.setDatabaseEnabled(z);
            }
        }
    }

    @TargetApi(5)
    @Deprecated
    public void setDatabasePath(String str) {
        if (this.c) {
            IX5WebSettings iX5WebSettings = this.a;
            if (iX5WebSettings != null) {
                iX5WebSettings.setDatabasePath(str);
                return;
            }
        }
        if (!this.c) {
            Object obj = this.b;
            if (obj != null) {
                i.a(obj, "setDatabasePath", new Class[]{String.class}, str);
            }
        }
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public synchronized void setDefaultFixedFontSize(int r2) {
        /*
        r1 = this;
        monitor-enter(r1);
        r0 = r1.c;	 Catch:{ all -> 0x0020 }
        if (r0 == 0) goto L_0x000f;
    L_0x0005:
        r0 = r1.a;	 Catch:{ all -> 0x0020 }
        if (r0 == 0) goto L_0x000f;
    L_0x0009:
        r0 = r1.a;	 Catch:{ all -> 0x0020 }
        r0.setDefaultFixedFontSize(r2);	 Catch:{ all -> 0x0020 }
        goto L_0x001c;
    L_0x000f:
        r0 = r1.c;	 Catch:{ all -> 0x0020 }
        if (r0 != 0) goto L_0x001e;
    L_0x0013:
        r0 = r1.b;	 Catch:{ all -> 0x0020 }
        if (r0 == 0) goto L_0x001e;
    L_0x0017:
        r0 = r1.b;	 Catch:{ all -> 0x0020 }
        r0.setDefaultFixedFontSize(r2);	 Catch:{ all -> 0x0020 }
    L_0x001c:
        monitor-exit(r1);
        return;
    L_0x001e:
        monitor-exit(r1);
        return;
    L_0x0020:
        r2 = move-exception;
        monitor-exit(r1);
        throw r2;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.WebSettings.setDefaultFixedFontSize(int):void");
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public synchronized void setDefaultFontSize(int r2) {
        /*
        r1 = this;
        monitor-enter(r1);
        r0 = r1.c;	 Catch:{ all -> 0x0020 }
        if (r0 == 0) goto L_0x000f;
    L_0x0005:
        r0 = r1.a;	 Catch:{ all -> 0x0020 }
        if (r0 == 0) goto L_0x000f;
    L_0x0009:
        r0 = r1.a;	 Catch:{ all -> 0x0020 }
        r0.setDefaultFontSize(r2);	 Catch:{ all -> 0x0020 }
        goto L_0x001c;
    L_0x000f:
        r0 = r1.c;	 Catch:{ all -> 0x0020 }
        if (r0 != 0) goto L_0x001e;
    L_0x0013:
        r0 = r1.b;	 Catch:{ all -> 0x0020 }
        if (r0 == 0) goto L_0x001e;
    L_0x0017:
        r0 = r1.b;	 Catch:{ all -> 0x0020 }
        r0.setDefaultFontSize(r2);	 Catch:{ all -> 0x0020 }
    L_0x001c:
        monitor-exit(r1);
        return;
    L_0x001e:
        monitor-exit(r1);
        return;
    L_0x0020:
        r2 = move-exception;
        monitor-exit(r1);
        throw r2;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.WebSettings.setDefaultFontSize(int):void");
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public synchronized void setDefaultTextEncodingName(java.lang.String r2) {
        /*
        r1 = this;
        monitor-enter(r1);
        r0 = r1.c;	 Catch:{ all -> 0x0020 }
        if (r0 == 0) goto L_0x000f;
    L_0x0005:
        r0 = r1.a;	 Catch:{ all -> 0x0020 }
        if (r0 == 0) goto L_0x000f;
    L_0x0009:
        r0 = r1.a;	 Catch:{ all -> 0x0020 }
        r0.setDefaultTextEncodingName(r2);	 Catch:{ all -> 0x0020 }
        goto L_0x001c;
    L_0x000f:
        r0 = r1.c;	 Catch:{ all -> 0x0020 }
        if (r0 != 0) goto L_0x001e;
    L_0x0013:
        r0 = r1.b;	 Catch:{ all -> 0x0020 }
        if (r0 == 0) goto L_0x001e;
    L_0x0017:
        r0 = r1.b;	 Catch:{ all -> 0x0020 }
        r0.setDefaultTextEncodingName(r2);	 Catch:{ all -> 0x0020 }
    L_0x001c:
        monitor-exit(r1);
        return;
    L_0x001e:
        monitor-exit(r1);
        return;
    L_0x0020:
        r2 = move-exception;
        monitor-exit(r1);
        throw r2;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.WebSettings.setDefaultTextEncodingName(java.lang.String):void");
    }

    @TargetApi(7)
    @Deprecated
    public void setDefaultZoom(ZoomDensity zoomDensity) {
        if (this.c) {
            IX5WebSettings iX5WebSettings = this.a;
            if (iX5WebSettings != null) {
                iX5WebSettings.setDefaultZoom(com.tencent.smtt.export.external.interfaces.IX5WebSettings.ZoomDensity.valueOf(zoomDensity.name()));
                return;
            }
        }
        if (!this.c) {
            android.webkit.WebSettings webSettings = this.b;
            if (webSettings != null) {
                webSettings.setDefaultZoom(android.webkit.WebSettings.ZoomDensity.valueOf(zoomDensity.name()));
            }
        }
    }

    @TargetApi(11)
    public void setDisplayZoomControls(boolean z) {
        if (this.c) {
            IX5WebSettings iX5WebSettings = this.a;
            if (iX5WebSettings != null) {
                iX5WebSettings.setDisplayZoomControls(z);
            }
        }
        if (!this.c) {
            Object obj = this.b;
            if (obj != null && VERSION.SDK_INT >= 11) {
                i.a(obj, "setDisplayZoomControls", new Class[]{Boolean.TYPE}, Boolean.valueOf(z));
            }
        }
    }

    @TargetApi(7)
    public void setDomStorageEnabled(boolean z) {
        if (this.c) {
            IX5WebSettings iX5WebSettings = this.a;
            if (iX5WebSettings != null) {
                iX5WebSettings.setDomStorageEnabled(z);
                return;
            }
        }
        if (!this.c) {
            android.webkit.WebSettings webSettings = this.b;
            if (webSettings != null) {
                webSettings.setDomStorageEnabled(z);
            }
        }
    }

    @TargetApi(11)
    @Deprecated
    public void setEnableSmoothTransition(boolean z) {
        if (this.c) {
            IX5WebSettings iX5WebSettings = this.a;
            if (iX5WebSettings != null) {
                iX5WebSettings.setEnableSmoothTransition(z);
                return;
            }
        }
        if (!this.c) {
            Object obj = this.b;
            if (obj != null && VERSION.SDK_INT >= 11) {
                i.a(obj, "setEnableSmoothTransition", new Class[]{Boolean.TYPE}, Boolean.valueOf(z));
            }
        }
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public synchronized void setFantasyFontFamily(java.lang.String r2) {
        /*
        r1 = this;
        monitor-enter(r1);
        r0 = r1.c;	 Catch:{ all -> 0x0020 }
        if (r0 == 0) goto L_0x000f;
    L_0x0005:
        r0 = r1.a;	 Catch:{ all -> 0x0020 }
        if (r0 == 0) goto L_0x000f;
    L_0x0009:
        r0 = r1.a;	 Catch:{ all -> 0x0020 }
        r0.setFantasyFontFamily(r2);	 Catch:{ all -> 0x0020 }
        goto L_0x001c;
    L_0x000f:
        r0 = r1.c;	 Catch:{ all -> 0x0020 }
        if (r0 != 0) goto L_0x001e;
    L_0x0013:
        r0 = r1.b;	 Catch:{ all -> 0x0020 }
        if (r0 == 0) goto L_0x001e;
    L_0x0017:
        r0 = r1.b;	 Catch:{ all -> 0x0020 }
        r0.setFantasyFontFamily(r2);	 Catch:{ all -> 0x0020 }
    L_0x001c:
        monitor-exit(r1);
        return;
    L_0x001e:
        monitor-exit(r1);
        return;
    L_0x0020:
        r2 = move-exception;
        monitor-exit(r1);
        throw r2;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.WebSettings.setFantasyFontFamily(java.lang.String):void");
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public synchronized void setFixedFontFamily(java.lang.String r2) {
        /*
        r1 = this;
        monitor-enter(r1);
        r0 = r1.c;	 Catch:{ all -> 0x0020 }
        if (r0 == 0) goto L_0x000f;
    L_0x0005:
        r0 = r1.a;	 Catch:{ all -> 0x0020 }
        if (r0 == 0) goto L_0x000f;
    L_0x0009:
        r0 = r1.a;	 Catch:{ all -> 0x0020 }
        r0.setFixedFontFamily(r2);	 Catch:{ all -> 0x0020 }
        goto L_0x001c;
    L_0x000f:
        r0 = r1.c;	 Catch:{ all -> 0x0020 }
        if (r0 != 0) goto L_0x001e;
    L_0x0013:
        r0 = r1.b;	 Catch:{ all -> 0x0020 }
        if (r0 == 0) goto L_0x001e;
    L_0x0017:
        r0 = r1.b;	 Catch:{ all -> 0x0020 }
        r0.setFixedFontFamily(r2);	 Catch:{ all -> 0x0020 }
    L_0x001c:
        monitor-exit(r1);
        return;
    L_0x001e:
        monitor-exit(r1);
        return;
    L_0x0020:
        r2 = move-exception;
        monitor-exit(r1);
        throw r2;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.WebSettings.setFixedFontFamily(java.lang.String):void");
    }

    @TargetApi(5)
    @Deprecated
    public void setGeolocationDatabasePath(String str) {
        if (this.c) {
            IX5WebSettings iX5WebSettings = this.a;
            if (iX5WebSettings != null) {
                iX5WebSettings.setGeolocationDatabasePath(str);
                return;
            }
        }
        if (!this.c) {
            android.webkit.WebSettings webSettings = this.b;
            if (webSettings != null) {
                webSettings.setGeolocationDatabasePath(str);
            }
        }
    }

    @TargetApi(5)
    public void setGeolocationEnabled(boolean z) {
        if (this.c) {
            IX5WebSettings iX5WebSettings = this.a;
            if (iX5WebSettings != null) {
                iX5WebSettings.setGeolocationEnabled(z);
                return;
            }
        }
        if (!this.c) {
            android.webkit.WebSettings webSettings = this.b;
            if (webSettings != null) {
                webSettings.setGeolocationEnabled(z);
            }
        }
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public synchronized void setJavaScriptCanOpenWindowsAutomatically(boolean r2) {
        /*
        r1 = this;
        monitor-enter(r1);
        r0 = r1.c;	 Catch:{ all -> 0x0020 }
        if (r0 == 0) goto L_0x000f;
    L_0x0005:
        r0 = r1.a;	 Catch:{ all -> 0x0020 }
        if (r0 == 0) goto L_0x000f;
    L_0x0009:
        r0 = r1.a;	 Catch:{ all -> 0x0020 }
        r0.setJavaScriptCanOpenWindowsAutomatically(r2);	 Catch:{ all -> 0x0020 }
        goto L_0x001c;
    L_0x000f:
        r0 = r1.c;	 Catch:{ all -> 0x0020 }
        if (r0 != 0) goto L_0x001e;
    L_0x0013:
        r0 = r1.b;	 Catch:{ all -> 0x0020 }
        if (r0 == 0) goto L_0x001e;
    L_0x0017:
        r0 = r1.b;	 Catch:{ all -> 0x0020 }
        r0.setJavaScriptCanOpenWindowsAutomatically(r2);	 Catch:{ all -> 0x0020 }
    L_0x001c:
        monitor-exit(r1);
        return;
    L_0x001e:
        monitor-exit(r1);
        return;
    L_0x0020:
        r2 = move-exception;
        monitor-exit(r1);
        throw r2;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.WebSettings.setJavaScriptCanOpenWindowsAutomatically(boolean):void");
    }

    @Deprecated
    public void setJavaScriptEnabled(boolean z) {
        try {
            if (this.c && this.a != null) {
                this.a.setJavaScriptEnabled(z);
            } else if (!this.c && this.b != null) {
                this.b.setJavaScriptEnabled(z);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public void setLayoutAlgorithm(LayoutAlgorithm layoutAlgorithm) {
        if (this.c) {
            IX5WebSettings iX5WebSettings = this.a;
            if (iX5WebSettings != null) {
                iX5WebSettings.setLayoutAlgorithm(com.tencent.smtt.export.external.interfaces.IX5WebSettings.LayoutAlgorithm.valueOf(layoutAlgorithm.name()));
                return;
            }
        }
        if (!this.c) {
            android.webkit.WebSettings webSettings = this.b;
            if (webSettings != null) {
                webSettings.setLayoutAlgorithm(android.webkit.WebSettings.LayoutAlgorithm.valueOf(layoutAlgorithm.name()));
            }
        }
    }

    @Deprecated
    public void setLightTouchEnabled(boolean z) {
        if (this.c) {
            IX5WebSettings iX5WebSettings = this.a;
            if (iX5WebSettings != null) {
                iX5WebSettings.setLightTouchEnabled(z);
                return;
            }
        }
        if (!this.c) {
            android.webkit.WebSettings webSettings = this.b;
            if (webSettings != null) {
                webSettings.setLightTouchEnabled(z);
            }
        }
    }

    @TargetApi(7)
    public void setLoadWithOverviewMode(boolean z) {
        if (this.c) {
            IX5WebSettings iX5WebSettings = this.a;
            if (iX5WebSettings != null) {
                iX5WebSettings.setLoadWithOverviewMode(z);
                return;
            }
        }
        if (!this.c) {
            android.webkit.WebSettings webSettings = this.b;
            if (webSettings != null) {
                webSettings.setLoadWithOverviewMode(z);
            }
        }
    }

    public void setLoadsImagesAutomatically(boolean z) {
        if (this.c) {
            IX5WebSettings iX5WebSettings = this.a;
            if (iX5WebSettings != null) {
                iX5WebSettings.setLoadsImagesAutomatically(z);
                return;
            }
        }
        if (!this.c) {
            android.webkit.WebSettings webSettings = this.b;
            if (webSettings != null) {
                webSettings.setLoadsImagesAutomatically(z);
            }
        }
    }

    @TargetApi(17)
    public void setMediaPlaybackRequiresUserGesture(boolean z) {
        if (this.c) {
            IX5WebSettings iX5WebSettings = this.a;
            if (iX5WebSettings != null) {
                iX5WebSettings.setMediaPlaybackRequiresUserGesture(z);
            }
        }
        if (!this.c) {
            Object obj = this.b;
            if (obj != null && VERSION.SDK_INT >= 17) {
                i.a(obj, "setMediaPlaybackRequiresUserGesture", new Class[]{Boolean.TYPE}, Boolean.valueOf(z));
            }
        }
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public synchronized void setMinimumFontSize(int r2) {
        /*
        r1 = this;
        monitor-enter(r1);
        r0 = r1.c;	 Catch:{ all -> 0x0020 }
        if (r0 == 0) goto L_0x000f;
    L_0x0005:
        r0 = r1.a;	 Catch:{ all -> 0x0020 }
        if (r0 == 0) goto L_0x000f;
    L_0x0009:
        r0 = r1.a;	 Catch:{ all -> 0x0020 }
        r0.setMinimumFontSize(r2);	 Catch:{ all -> 0x0020 }
        goto L_0x001c;
    L_0x000f:
        r0 = r1.c;	 Catch:{ all -> 0x0020 }
        if (r0 != 0) goto L_0x001e;
    L_0x0013:
        r0 = r1.b;	 Catch:{ all -> 0x0020 }
        if (r0 == 0) goto L_0x001e;
    L_0x0017:
        r0 = r1.b;	 Catch:{ all -> 0x0020 }
        r0.setMinimumFontSize(r2);	 Catch:{ all -> 0x0020 }
    L_0x001c:
        monitor-exit(r1);
        return;
    L_0x001e:
        monitor-exit(r1);
        return;
    L_0x0020:
        r2 = move-exception;
        monitor-exit(r1);
        throw r2;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.WebSettings.setMinimumFontSize(int):void");
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public synchronized void setMinimumLogicalFontSize(int r2) {
        /*
        r1 = this;
        monitor-enter(r1);
        r0 = r1.c;	 Catch:{ all -> 0x0020 }
        if (r0 == 0) goto L_0x000f;
    L_0x0005:
        r0 = r1.a;	 Catch:{ all -> 0x0020 }
        if (r0 == 0) goto L_0x000f;
    L_0x0009:
        r0 = r1.a;	 Catch:{ all -> 0x0020 }
        r0.setMinimumLogicalFontSize(r2);	 Catch:{ all -> 0x0020 }
        goto L_0x001c;
    L_0x000f:
        r0 = r1.c;	 Catch:{ all -> 0x0020 }
        if (r0 != 0) goto L_0x001e;
    L_0x0013:
        r0 = r1.b;	 Catch:{ all -> 0x0020 }
        if (r0 == 0) goto L_0x001e;
    L_0x0017:
        r0 = r1.b;	 Catch:{ all -> 0x0020 }
        r0.setMinimumLogicalFontSize(r2);	 Catch:{ all -> 0x0020 }
    L_0x001c:
        monitor-exit(r1);
        return;
    L_0x001e:
        monitor-exit(r1);
        return;
    L_0x0020:
        r2 = move-exception;
        monitor-exit(r1);
        throw r2;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.WebSettings.setMinimumLogicalFontSize(int):void");
    }

    @TargetApi(21)
    public void setMixedContentMode(int i) {
        if ((!this.c || this.a == null) && !this.c) {
            Object obj = this.b;
            if (obj != null && VERSION.SDK_INT >= 21) {
                i.a(obj, "setMixedContentMode", new Class[]{Integer.TYPE}, Integer.valueOf(i));
            }
        }
    }

    @Deprecated
    public void setNavDump(boolean z) {
        if (this.c) {
            IX5WebSettings iX5WebSettings = this.a;
            if (iX5WebSettings != null) {
                iX5WebSettings.setNavDump(z);
                return;
            }
        }
        if (!this.c) {
            Object obj = this.b;
            if (obj != null) {
                i.a(obj, "setNavDump", new Class[]{Boolean.TYPE}, Boolean.valueOf(z));
            }
        }
    }

    public void setNeedInitialFocus(boolean z) {
        if (this.c) {
            IX5WebSettings iX5WebSettings = this.a;
            if (iX5WebSettings != null) {
                iX5WebSettings.setNeedInitialFocus(z);
                return;
            }
        }
        if (!this.c) {
            android.webkit.WebSettings webSettings = this.b;
            if (webSettings != null) {
                webSettings.setNeedInitialFocus(z);
            }
        }
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    @android.annotation.TargetApi(8)
    @java.lang.Deprecated
    public synchronized void setPluginState(com.tencent.smtt.sdk.WebSettings.PluginState r7) {
        /*
        r6 = this;
        monitor-enter(r6);
        r0 = r6.c;	 Catch:{ all -> 0x0044 }
        if (r0 == 0) goto L_0x0017;
    L_0x0005:
        r0 = r6.a;	 Catch:{ all -> 0x0044 }
        if (r0 == 0) goto L_0x0017;
    L_0x0009:
        r0 = r6.a;	 Catch:{ all -> 0x0044 }
        r7 = r7.name();	 Catch:{ all -> 0x0044 }
        r7 = com.tencent.smtt.export.external.interfaces.IX5WebSettings.PluginState.valueOf(r7);	 Catch:{ all -> 0x0044 }
        r0.setPluginState(r7);	 Catch:{ all -> 0x0044 }
        goto L_0x0040;
    L_0x0017:
        r0 = r6.c;	 Catch:{ all -> 0x0044 }
        if (r0 != 0) goto L_0x0042;
    L_0x001b:
        r0 = r6.b;	 Catch:{ all -> 0x0044 }
        if (r0 == 0) goto L_0x0042;
    L_0x001f:
        r0 = android.os.Build.VERSION.SDK_INT;	 Catch:{ all -> 0x0044 }
        r1 = 8;
        if (r0 < r1) goto L_0x0040;
    L_0x0025:
        r7 = r7.name();	 Catch:{ all -> 0x0044 }
        r7 = android.webkit.WebSettings.PluginState.valueOf(r7);	 Catch:{ all -> 0x0044 }
        r0 = r6.b;	 Catch:{ all -> 0x0044 }
        r1 = "setPluginState";
        r2 = 1;
        r3 = new java.lang.Class[r2];	 Catch:{ all -> 0x0044 }
        r4 = android.webkit.WebSettings.PluginState.class;
        r5 = 0;
        r3[r5] = r4;	 Catch:{ all -> 0x0044 }
        r2 = new java.lang.Object[r2];	 Catch:{ all -> 0x0044 }
        r2[r5] = r7;	 Catch:{ all -> 0x0044 }
        com.tencent.smtt.utils.i.a(r0, r1, r3, r2);	 Catch:{ all -> 0x0044 }
    L_0x0040:
        monitor-exit(r6);
        return;
    L_0x0042:
        monitor-exit(r6);
        return;
    L_0x0044:
        r7 = move-exception;
        monitor-exit(r6);
        throw r7;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.WebSettings.setPluginState(com.tencent.smtt.sdk.WebSettings$PluginState):void");
    }

    @Deprecated
    public void setPluginsEnabled(boolean z) {
        if (this.c) {
            IX5WebSettings iX5WebSettings = this.a;
            if (iX5WebSettings != null) {
                iX5WebSettings.setPluginsEnabled(z);
                return;
            }
        }
        if (!this.c) {
            Object obj = this.b;
            if (obj != null) {
                i.a(obj, "setPluginsEnabled", new Class[]{Boolean.TYPE}, Boolean.valueOf(z));
            }
        }
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    @java.lang.Deprecated
    public synchronized void setPluginsPath(java.lang.String r7) {
        /*
        r6 = this;
        monitor-enter(r6);
        r0 = r6.c;	 Catch:{ all -> 0x002e }
        if (r0 == 0) goto L_0x000f;
    L_0x0005:
        r0 = r6.a;	 Catch:{ all -> 0x002e }
        if (r0 == 0) goto L_0x000f;
    L_0x0009:
        r0 = r6.a;	 Catch:{ all -> 0x002e }
        r0.setPluginsPath(r7);	 Catch:{ all -> 0x002e }
        goto L_0x002a;
    L_0x000f:
        r0 = r6.c;	 Catch:{ all -> 0x002e }
        if (r0 != 0) goto L_0x002c;
    L_0x0013:
        r0 = r6.b;	 Catch:{ all -> 0x002e }
        if (r0 == 0) goto L_0x002c;
    L_0x0017:
        r0 = r6.b;	 Catch:{ all -> 0x002e }
        r1 = "setPluginsPath";
        r2 = 1;
        r3 = new java.lang.Class[r2];	 Catch:{ all -> 0x002e }
        r4 = java.lang.String.class;
        r5 = 0;
        r3[r5] = r4;	 Catch:{ all -> 0x002e }
        r2 = new java.lang.Object[r2];	 Catch:{ all -> 0x002e }
        r2[r5] = r7;	 Catch:{ all -> 0x002e }
        com.tencent.smtt.utils.i.a(r0, r1, r3, r2);	 Catch:{ all -> 0x002e }
    L_0x002a:
        monitor-exit(r6);
        return;
    L_0x002c:
        monitor-exit(r6);
        return;
    L_0x002e:
        r7 = move-exception;
        monitor-exit(r6);
        throw r7;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.WebSettings.setPluginsPath(java.lang.String):void");
    }

    @Deprecated
    public void setRenderPriority(RenderPriority renderPriority) {
        if (this.c) {
            IX5WebSettings iX5WebSettings = this.a;
            if (iX5WebSettings != null) {
                iX5WebSettings.setRenderPriority(com.tencent.smtt.export.external.interfaces.IX5WebSettings.RenderPriority.valueOf(renderPriority.name()));
                return;
            }
        }
        if (!this.c) {
            android.webkit.WebSettings webSettings = this.b;
            if (webSettings != null) {
                webSettings.setRenderPriority(android.webkit.WebSettings.RenderPriority.valueOf(renderPriority.name()));
            }
        }
    }

    public void setSafeBrowsingEnabled(boolean z) {
        if (!this.c) {
            android.webkit.WebSettings webSettings = this.b;
            if (webSettings != null) {
                if (VERSION.SDK_INT >= 26) {
                    webSettings.setSafeBrowsingEnabled(z);
                    return;
                }
                return;
            }
        }
        if (this.c) {
            IX5WebSettings iX5WebSettings = this.a;
            if (iX5WebSettings != null) {
                try {
                    iX5WebSettings.setSafeBrowsingEnabled(z);
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }
        }
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public synchronized void setSansSerifFontFamily(java.lang.String r2) {
        /*
        r1 = this;
        monitor-enter(r1);
        r0 = r1.c;	 Catch:{ all -> 0x0020 }
        if (r0 == 0) goto L_0x000f;
    L_0x0005:
        r0 = r1.a;	 Catch:{ all -> 0x0020 }
        if (r0 == 0) goto L_0x000f;
    L_0x0009:
        r0 = r1.a;	 Catch:{ all -> 0x0020 }
        r0.setSansSerifFontFamily(r2);	 Catch:{ all -> 0x0020 }
        goto L_0x001c;
    L_0x000f:
        r0 = r1.c;	 Catch:{ all -> 0x0020 }
        if (r0 != 0) goto L_0x001e;
    L_0x0013:
        r0 = r1.b;	 Catch:{ all -> 0x0020 }
        if (r0 == 0) goto L_0x001e;
    L_0x0017:
        r0 = r1.b;	 Catch:{ all -> 0x0020 }
        r0.setSansSerifFontFamily(r2);	 Catch:{ all -> 0x0020 }
    L_0x001c:
        monitor-exit(r1);
        return;
    L_0x001e:
        monitor-exit(r1);
        return;
    L_0x0020:
        r2 = move-exception;
        monitor-exit(r1);
        throw r2;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.WebSettings.setSansSerifFontFamily(java.lang.String):void");
    }

    @Deprecated
    public void setSaveFormData(boolean z) {
        if (this.c) {
            IX5WebSettings iX5WebSettings = this.a;
            if (iX5WebSettings != null) {
                iX5WebSettings.setSaveFormData(z);
                return;
            }
        }
        if (!this.c) {
            android.webkit.WebSettings webSettings = this.b;
            if (webSettings != null) {
                webSettings.setSaveFormData(z);
            }
        }
    }

    @Deprecated
    public void setSavePassword(boolean z) {
        if (this.c) {
            IX5WebSettings iX5WebSettings = this.a;
            if (iX5WebSettings != null) {
                iX5WebSettings.setSavePassword(z);
                return;
            }
        }
        if (!this.c) {
            android.webkit.WebSettings webSettings = this.b;
            if (webSettings != null) {
                webSettings.setSavePassword(z);
            }
        }
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public synchronized void setSerifFontFamily(java.lang.String r2) {
        /*
        r1 = this;
        monitor-enter(r1);
        r0 = r1.c;	 Catch:{ all -> 0x0020 }
        if (r0 == 0) goto L_0x000f;
    L_0x0005:
        r0 = r1.a;	 Catch:{ all -> 0x0020 }
        if (r0 == 0) goto L_0x000f;
    L_0x0009:
        r0 = r1.a;	 Catch:{ all -> 0x0020 }
        r0.setSerifFontFamily(r2);	 Catch:{ all -> 0x0020 }
        goto L_0x001c;
    L_0x000f:
        r0 = r1.c;	 Catch:{ all -> 0x0020 }
        if (r0 != 0) goto L_0x001e;
    L_0x0013:
        r0 = r1.b;	 Catch:{ all -> 0x0020 }
        if (r0 == 0) goto L_0x001e;
    L_0x0017:
        r0 = r1.b;	 Catch:{ all -> 0x0020 }
        r0.setSerifFontFamily(r2);	 Catch:{ all -> 0x0020 }
    L_0x001c:
        monitor-exit(r1);
        return;
    L_0x001e:
        monitor-exit(r1);
        return;
    L_0x0020:
        r2 = move-exception;
        monitor-exit(r1);
        throw r2;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.WebSettings.setSerifFontFamily(java.lang.String):void");
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public synchronized void setStandardFontFamily(java.lang.String r2) {
        /*
        r1 = this;
        monitor-enter(r1);
        r0 = r1.c;	 Catch:{ all -> 0x0020 }
        if (r0 == 0) goto L_0x000f;
    L_0x0005:
        r0 = r1.a;	 Catch:{ all -> 0x0020 }
        if (r0 == 0) goto L_0x000f;
    L_0x0009:
        r0 = r1.a;	 Catch:{ all -> 0x0020 }
        r0.setStandardFontFamily(r2);	 Catch:{ all -> 0x0020 }
        goto L_0x001c;
    L_0x000f:
        r0 = r1.c;	 Catch:{ all -> 0x0020 }
        if (r0 != 0) goto L_0x001e;
    L_0x0013:
        r0 = r1.b;	 Catch:{ all -> 0x0020 }
        if (r0 == 0) goto L_0x001e;
    L_0x0017:
        r0 = r1.b;	 Catch:{ all -> 0x0020 }
        r0.setStandardFontFamily(r2);	 Catch:{ all -> 0x0020 }
    L_0x001c:
        monitor-exit(r1);
        return;
    L_0x001e:
        monitor-exit(r1);
        return;
    L_0x0020:
        r2 = move-exception;
        monitor-exit(r1);
        throw r2;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.WebSettings.setStandardFontFamily(java.lang.String):void");
    }

    public void setSupportMultipleWindows(boolean z) {
        if (this.c) {
            IX5WebSettings iX5WebSettings = this.a;
            if (iX5WebSettings != null) {
                iX5WebSettings.setSupportMultipleWindows(z);
                return;
            }
        }
        if (!this.c) {
            android.webkit.WebSettings webSettings = this.b;
            if (webSettings != null) {
                webSettings.setSupportMultipleWindows(z);
            }
        }
    }

    public void setSupportZoom(boolean z) {
        if (this.c) {
            IX5WebSettings iX5WebSettings = this.a;
            if (iX5WebSettings != null) {
                iX5WebSettings.setSupportZoom(z);
                return;
            }
        }
        if (!this.c) {
            android.webkit.WebSettings webSettings = this.b;
            if (webSettings != null) {
                webSettings.setSupportZoom(z);
            }
        }
    }

    @Deprecated
    public void setTextSize(TextSize textSize) {
        if (this.c) {
            IX5WebSettings iX5WebSettings = this.a;
            if (iX5WebSettings != null) {
                iX5WebSettings.setTextSize(com.tencent.smtt.export.external.interfaces.IX5WebSettings.TextSize.valueOf(textSize.name()));
                return;
            }
        }
        if (!this.c) {
            android.webkit.WebSettings webSettings = this.b;
            if (webSettings != null) {
                webSettings.setTextSize(android.webkit.WebSettings.TextSize.valueOf(textSize.name()));
            }
        }
    }

    @android.annotation.TargetApi(14)
    public synchronized void setTextZoom(int r7) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r6 = this;
        monitor-enter(r6);
        r0 = r6.c;	 Catch:{ all -> 0x003e }
        if (r0 == 0) goto L_0x000f;	 Catch:{ all -> 0x003e }
    L_0x0005:
        r0 = r6.a;	 Catch:{ all -> 0x003e }
        if (r0 == 0) goto L_0x000f;	 Catch:{ all -> 0x003e }
    L_0x0009:
        r0 = r6.a;	 Catch:{ all -> 0x003e }
        r0.setTextZoom(r7);	 Catch:{ all -> 0x003e }
        goto L_0x003c;	 Catch:{ all -> 0x003e }
    L_0x000f:
        r0 = r6.c;	 Catch:{ all -> 0x003e }
        if (r0 != 0) goto L_0x003c;	 Catch:{ all -> 0x003e }
    L_0x0013:
        r0 = r6.b;	 Catch:{ all -> 0x003e }
        if (r0 == 0) goto L_0x003c;	 Catch:{ all -> 0x003e }
    L_0x0017:
        r0 = android.os.Build.VERSION.SDK_INT;	 Catch:{ all -> 0x003e }
        r1 = 14;
        if (r0 >= r1) goto L_0x001f;
    L_0x001d:
        monitor-exit(r6);
        return;
    L_0x001f:
        r0 = r6.b;	 Catch:{ Exception -> 0x0025 }
        r0.setTextZoom(r7);	 Catch:{ Exception -> 0x0025 }
        goto L_0x003c;
    L_0x0025:
        r0 = r6.b;	 Catch:{ all -> 0x003e }
        r1 = "setTextZoom";	 Catch:{ all -> 0x003e }
        r2 = 1;	 Catch:{ all -> 0x003e }
        r3 = new java.lang.Class[r2];	 Catch:{ all -> 0x003e }
        r4 = java.lang.Integer.TYPE;	 Catch:{ all -> 0x003e }
        r5 = 0;	 Catch:{ all -> 0x003e }
        r3[r5] = r4;	 Catch:{ all -> 0x003e }
        r2 = new java.lang.Object[r2];	 Catch:{ all -> 0x003e }
        r7 = java.lang.Integer.valueOf(r7);	 Catch:{ all -> 0x003e }
        r2[r5] = r7;	 Catch:{ all -> 0x003e }
        com.tencent.smtt.utils.i.a(r0, r1, r3, r2);	 Catch:{ all -> 0x003e }
    L_0x003c:
        monitor-exit(r6);
        return;
    L_0x003e:
        r7 = move-exception;
        monitor-exit(r6);
        throw r7;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.WebSettings.setTextZoom(int):void");
    }

    @Deprecated
    public void setUseWebViewBackgroundForOverscrollBackground(boolean z) {
        if (this.c) {
            IX5WebSettings iX5WebSettings = this.a;
            if (iX5WebSettings != null) {
                iX5WebSettings.setUseWebViewBackgroundForOverscrollBackground(z);
                return;
            }
        }
        if (!this.c) {
            Object obj = this.b;
            if (obj != null) {
                i.a(obj, "setUseWebViewBackgroundForOverscrollBackground", new Class[]{Boolean.TYPE}, Boolean.valueOf(z));
            }
        }
    }

    public void setUseWideViewPort(boolean z) {
        if (this.c) {
            IX5WebSettings iX5WebSettings = this.a;
            if (iX5WebSettings != null) {
                iX5WebSettings.setUseWideViewPort(z);
                return;
            }
        }
        if (!this.c) {
            android.webkit.WebSettings webSettings = this.b;
            if (webSettings != null) {
                webSettings.setUseWideViewPort(z);
            }
        }
    }

    public void setUserAgent(String str) {
        if (this.c) {
            IX5WebSettings iX5WebSettings = this.a;
            if (iX5WebSettings != null) {
                iX5WebSettings.setUserAgent(str);
                return;
            }
        }
        if (!this.c) {
            android.webkit.WebSettings webSettings = this.b;
            if (webSettings != null) {
                webSettings.setUserAgentString(str);
            }
        }
    }

    @TargetApi(3)
    public void setUserAgentString(String str) {
        if (this.c) {
            IX5WebSettings iX5WebSettings = this.a;
            if (iX5WebSettings != null) {
                iX5WebSettings.setUserAgentString(str);
                return;
            }
        }
        if (!this.c) {
            android.webkit.WebSettings webSettings = this.b;
            if (webSettings != null) {
                webSettings.setUserAgentString(str);
            }
        }
    }

    public synchronized boolean supportMultipleWindows() {
        if (this.c && this.a != null) {
            return this.a.supportMultipleWindows();
        } else if (this.c || this.b == null) {
            return false;
        } else {
            return this.b.supportMultipleWindows();
        }
    }

    public boolean supportZoom() {
        if (this.c) {
            IX5WebSettings iX5WebSettings = this.a;
            if (iX5WebSettings != null) {
                return iX5WebSettings.supportZoom();
            }
        }
        if (!this.c) {
            android.webkit.WebSettings webSettings = this.b;
            if (webSettings != null) {
                return webSettings.supportZoom();
            }
        }
        return false;
    }
}
