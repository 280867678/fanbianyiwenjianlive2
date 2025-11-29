package com.tencent.smtt.sdk;

import android.annotation.TargetApi;
import android.content.Context;
import android.os.Build;
import android.webkit.WebSettings;
import com.tencent.smtt.export.external.interfaces.IX5WebSettings;
import com.tencent.smtt.utils.C4902i;

/* loaded from: classes2.dex */
public class WebSettings {
    public static final int LOAD_CACHE_ELSE_NETWORK = 1;
    public static final int LOAD_CACHE_ONLY = 3;
    public static final int LOAD_DEFAULT = -1;
    public static final int LOAD_NORMAL = 0;
    public static final int LOAD_NO_CACHE = 2;

    /* renamed from: a */
    public IX5WebSettings f33424a;

    /* renamed from: b */
    public android.webkit.WebSettings f33425b;

    /* renamed from: c */
    public boolean f33426c;

    /* loaded from: classes2.dex */
    public enum LayoutAlgorithm {
        NORMAL,
        SINGLE_COLUMN,
        NARROW_COLUMNS
    }

    /* loaded from: classes2.dex */
    public enum PluginState {
        ON,
        ON_DEMAND,
        OFF
    }

    /* loaded from: classes2.dex */
    public enum RenderPriority {
        NORMAL,
        HIGH,
        LOW
    }

    /* loaded from: classes2.dex */
    public enum TextSize {
        SMALLEST(50),
        SMALLER(75),
        NORMAL(100),
        LARGER(125),
        LARGEST(150);
        
        public int value;

        TextSize(int i) {
            this.value = i;
        }
    }

    /* loaded from: classes2.dex */
    public enum ZoomDensity {
        FAR(150),
        MEDIUM(100),
        CLOSE(75);
        
        public int value;

        ZoomDensity(int i) {
            this.value = i;
        }
    }

    public WebSettings(android.webkit.WebSettings webSettings) {
        this.f33424a = null;
        this.f33425b = null;
        this.f33426c = false;
        this.f33424a = null;
        this.f33425b = webSettings;
        this.f33426c = false;
    }

    public WebSettings(IX5WebSettings iX5WebSettings) {
        this.f33424a = null;
        this.f33425b = null;
        this.f33426c = false;
        this.f33424a = iX5WebSettings;
        this.f33425b = null;
        this.f33426c = true;
    }

    @TargetApi(17)
    public static String getDefaultUserAgent(Context context) {
        Object a;
        if (C4851u.m7803a().m7800b()) {
            return C4851u.m7803a().m7798c().m7695i(context);
        }
        if (Build.VERSION.SDK_INT >= 17 && (a = C4902i.m7521a((Class<?>) android.webkit.WebSettings.class, "getDefaultUserAgent", (Class<?>[]) new Class[]{Context.class}, context)) != null) {
            return (String) a;
        }
        return null;
    }

    @Deprecated
    public boolean enableSmoothTransition() {
        android.webkit.WebSettings webSettings;
        Object a;
        IX5WebSettings iX5WebSettings;
        if (this.f33426c && (iX5WebSettings = this.f33424a) != null) {
            return iX5WebSettings.enableSmoothTransition();
        }
        if (this.f33426c || (webSettings = this.f33425b) == null || Build.VERSION.SDK_INT < 11 || (a = C4902i.m7520a(webSettings, "enableSmoothTransition")) == null) {
            return false;
        }
        return ((Boolean) a).booleanValue();
    }

    @TargetApi(11)
    public boolean getAllowContentAccess() {
        android.webkit.WebSettings webSettings;
        Object a;
        IX5WebSettings iX5WebSettings;
        if (this.f33426c && (iX5WebSettings = this.f33424a) != null) {
            return iX5WebSettings.getAllowContentAccess();
        }
        if (this.f33426c || (webSettings = this.f33425b) == null || Build.VERSION.SDK_INT < 11 || (a = C4902i.m7520a(webSettings, "getAllowContentAccess")) == null) {
            return false;
        }
        return ((Boolean) a).booleanValue();
    }

    @TargetApi(3)
    public boolean getAllowFileAccess() {
        android.webkit.WebSettings webSettings;
        IX5WebSettings iX5WebSettings;
        if (this.f33426c && (iX5WebSettings = this.f33424a) != null) {
            return iX5WebSettings.getAllowFileAccess();
        }
        if (this.f33426c || (webSettings = this.f33425b) == null) {
            return false;
        }
        return webSettings.getAllowFileAccess();
    }

    public synchronized boolean getBlockNetworkImage() {
        if (this.f33426c && this.f33424a != null) {
            return this.f33424a.getBlockNetworkImage();
        } else if (this.f33426c || this.f33425b == null) {
            return false;
        } else {
            return this.f33425b.getBlockNetworkImage();
        }
    }

    @TargetApi(8)
    public synchronized boolean getBlockNetworkLoads() {
        if (this.f33426c && this.f33424a != null) {
            return this.f33424a.getBlockNetworkLoads();
        } else if (this.f33426c || this.f33425b == null) {
            return false;
        } else {
            if (Build.VERSION.SDK_INT < 8) {
                return false;
            }
            return this.f33425b.getBlockNetworkLoads();
        }
    }

    @TargetApi(3)
    public boolean getBuiltInZoomControls() {
        android.webkit.WebSettings webSettings;
        IX5WebSettings iX5WebSettings;
        if (this.f33426c && (iX5WebSettings = this.f33424a) != null) {
            return iX5WebSettings.getBuiltInZoomControls();
        }
        if (this.f33426c || (webSettings = this.f33425b) == null) {
            return false;
        }
        return webSettings.getBuiltInZoomControls();
    }

    public int getCacheMode() {
        android.webkit.WebSettings webSettings;
        IX5WebSettings iX5WebSettings;
        if (this.f33426c && (iX5WebSettings = this.f33424a) != null) {
            return iX5WebSettings.getCacheMode();
        }
        if (this.f33426c || (webSettings = this.f33425b) == null) {
            return 0;
        }
        return webSettings.getCacheMode();
    }

    public synchronized String getCursiveFontFamily() {
        if (this.f33426c && this.f33424a != null) {
            return this.f33424a.getCursiveFontFamily();
        } else if (this.f33426c || this.f33425b == null) {
            return "";
        } else {
            return this.f33425b.getCursiveFontFamily();
        }
    }

    @TargetApi(5)
    public synchronized boolean getDatabaseEnabled() {
        if (this.f33426c && this.f33424a != null) {
            return this.f33424a.getDatabaseEnabled();
        } else if (this.f33426c || this.f33425b == null) {
            return false;
        } else {
            return this.f33425b.getDatabaseEnabled();
        }
    }

    @TargetApi(5)
    public synchronized String getDatabasePath() {
        if (this.f33426c && this.f33424a != null) {
            return this.f33424a.getDatabasePath();
        } else if (this.f33426c || this.f33425b == null) {
            return "";
        } else {
            return this.f33425b.getDatabasePath();
        }
    }

    public synchronized int getDefaultFixedFontSize() {
        if (this.f33426c && this.f33424a != null) {
            return this.f33424a.getDefaultFixedFontSize();
        } else if (this.f33426c || this.f33425b == null) {
            return 0;
        } else {
            return this.f33425b.getDefaultFixedFontSize();
        }
    }

    public synchronized int getDefaultFontSize() {
        if (this.f33426c && this.f33424a != null) {
            return this.f33424a.getDefaultFontSize();
        } else if (this.f33426c || this.f33425b == null) {
            return 0;
        } else {
            return this.f33425b.getDefaultFontSize();
        }
    }

    public synchronized String getDefaultTextEncodingName() {
        if (this.f33426c && this.f33424a != null) {
            return this.f33424a.getDefaultTextEncodingName();
        } else if (this.f33426c || this.f33425b == null) {
            return "";
        } else {
            return this.f33425b.getDefaultTextEncodingName();
        }
    }

    @TargetApi(7)
    public ZoomDensity getDefaultZoom() {
        android.webkit.WebSettings webSettings;
        String name;
        IX5WebSettings iX5WebSettings;
        if (this.f33426c && (iX5WebSettings = this.f33424a) != null) {
            name = iX5WebSettings.getDefaultZoom().name();
        } else if (this.f33426c || (webSettings = this.f33425b) == null) {
            return null;
        } else {
            name = webSettings.getDefaultZoom().name();
        }
        return ZoomDensity.valueOf(name);
    }

    @TargetApi(11)
    public boolean getDisplayZoomControls() {
        android.webkit.WebSettings webSettings;
        Object a;
        IX5WebSettings iX5WebSettings;
        if (this.f33426c && (iX5WebSettings = this.f33424a) != null) {
            return iX5WebSettings.getDisplayZoomControls();
        }
        if (this.f33426c || (webSettings = this.f33425b) == null || Build.VERSION.SDK_INT < 11 || (a = C4902i.m7520a(webSettings, "getDisplayZoomControls")) == null) {
            return false;
        }
        return ((Boolean) a).booleanValue();
    }

    @TargetApi(7)
    public synchronized boolean getDomStorageEnabled() {
        if (this.f33426c && this.f33424a != null) {
            return this.f33424a.getDomStorageEnabled();
        } else if (this.f33426c || this.f33425b == null) {
            return false;
        } else {
            return this.f33425b.getDomStorageEnabled();
        }
    }

    public synchronized String getFantasyFontFamily() {
        if (this.f33426c && this.f33424a != null) {
            return this.f33424a.getFantasyFontFamily();
        } else if (this.f33426c || this.f33425b == null) {
            return "";
        } else {
            return this.f33425b.getFantasyFontFamily();
        }
    }

    public synchronized String getFixedFontFamily() {
        if (this.f33426c && this.f33424a != null) {
            return this.f33424a.getFixedFontFamily();
        } else if (this.f33426c || this.f33425b == null) {
            return "";
        } else {
            return this.f33425b.getFixedFontFamily();
        }
    }

    public synchronized boolean getJavaScriptCanOpenWindowsAutomatically() {
        if (this.f33426c && this.f33424a != null) {
            return this.f33424a.getJavaScriptCanOpenWindowsAutomatically();
        } else if (this.f33426c || this.f33425b == null) {
            return false;
        } else {
            return this.f33425b.getJavaScriptCanOpenWindowsAutomatically();
        }
    }

    public synchronized boolean getJavaScriptEnabled() {
        if (this.f33426c && this.f33424a != null) {
            return this.f33424a.getJavaScriptEnabled();
        } else if (this.f33426c || this.f33425b == null) {
            return false;
        } else {
            return this.f33425b.getJavaScriptEnabled();
        }
    }

    public synchronized LayoutAlgorithm getLayoutAlgorithm() {
        if (this.f33426c && this.f33424a != null) {
            return LayoutAlgorithm.valueOf(this.f33424a.getLayoutAlgorithm().name());
        } else if (this.f33426c || this.f33425b == null) {
            return null;
        } else {
            return LayoutAlgorithm.valueOf(this.f33425b.getLayoutAlgorithm().name());
        }
    }

    public boolean getLightTouchEnabled() {
        android.webkit.WebSettings webSettings;
        IX5WebSettings iX5WebSettings;
        if (this.f33426c && (iX5WebSettings = this.f33424a) != null) {
            return iX5WebSettings.getLightTouchEnabled();
        }
        if (this.f33426c || (webSettings = this.f33425b) == null) {
            return false;
        }
        return webSettings.getLightTouchEnabled();
    }

    @TargetApi(7)
    public boolean getLoadWithOverviewMode() {
        android.webkit.WebSettings webSettings;
        IX5WebSettings iX5WebSettings;
        if (this.f33426c && (iX5WebSettings = this.f33424a) != null) {
            return iX5WebSettings.getLoadWithOverviewMode();
        }
        if (this.f33426c || (webSettings = this.f33425b) == null) {
            return false;
        }
        return webSettings.getLoadWithOverviewMode();
    }

    public synchronized boolean getLoadsImagesAutomatically() {
        if (this.f33426c && this.f33424a != null) {
            return this.f33424a.getLoadsImagesAutomatically();
        } else if (this.f33426c || this.f33425b == null) {
            return false;
        } else {
            return this.f33425b.getLoadsImagesAutomatically();
        }
    }

    @TargetApi(17)
    public boolean getMediaPlaybackRequiresUserGesture() {
        android.webkit.WebSettings webSettings;
        Object a;
        IX5WebSettings iX5WebSettings;
        if (this.f33426c && (iX5WebSettings = this.f33424a) != null) {
            return iX5WebSettings.getMediaPlaybackRequiresUserGesture();
        }
        if (this.f33426c || (webSettings = this.f33425b) == null || Build.VERSION.SDK_INT < 17 || (a = C4902i.m7520a(webSettings, "getMediaPlaybackRequiresUserGesture")) == null) {
            return false;
        }
        return ((Boolean) a).booleanValue();
    }

    public synchronized int getMinimumFontSize() {
        if (this.f33426c && this.f33424a != null) {
            return this.f33424a.getMinimumFontSize();
        } else if (this.f33426c || this.f33425b == null) {
            return 0;
        } else {
            return this.f33425b.getMinimumFontSize();
        }
    }

    public synchronized int getMinimumLogicalFontSize() {
        if (this.f33426c && this.f33424a != null) {
            return this.f33424a.getMinimumLogicalFontSize();
        } else if (this.f33426c || this.f33425b == null) {
            return 0;
        } else {
            return this.f33425b.getMinimumLogicalFontSize();
        }
    }

    public synchronized int getMixedContentMode() {
        int i = -1;
        if (this.f33426c && this.f33424a != null) {
            return this.f33424a.getMixedContentMode();
        } else if (Build.VERSION.SDK_INT < 21) {
            return -1;
        } else {
            Object a = C4902i.m7518a(this.f33425b, "getMixedContentMode", new Class[0], new Object[0]);
            if (a != null) {
                i = ((Integer) a).intValue();
            }
            return i;
        }
    }

    public boolean getNavDump() {
        android.webkit.WebSettings webSettings;
        Object a;
        IX5WebSettings iX5WebSettings;
        if (this.f33426c && (iX5WebSettings = this.f33424a) != null) {
            return iX5WebSettings.getNavDump();
        }
        if (this.f33426c || (webSettings = this.f33425b) == null || (a = C4902i.m7520a(webSettings, "getNavDump")) == null) {
            return false;
        }
        return ((Boolean) a).booleanValue();
    }

    @TargetApi(8)
    @Deprecated
    public synchronized PluginState getPluginState() {
        if (this.f33426c && this.f33424a != null) {
            return PluginState.valueOf(this.f33424a.getPluginState().name());
        } else if (this.f33426c || this.f33425b == null) {
            return null;
        } else {
            if (Build.VERSION.SDK_INT < 8) {
                return null;
            }
            Object a = C4902i.m7520a(this.f33425b, "getPluginState");
            if (a == null) {
                return null;
            }
            return PluginState.valueOf(((WebSettings.PluginState) a).name());
        }
    }

    @TargetApi(8)
    @Deprecated
    public synchronized boolean getPluginsEnabled() {
        if (!this.f33426c || this.f33424a == null) {
            boolean z = false;
            if (this.f33426c || this.f33425b == null) {
                return false;
            }
            if (Build.VERSION.SDK_INT <= 17) {
                Object a = C4902i.m7520a(this.f33425b, "getPluginsEnabled");
                if (a != null) {
                    z = ((Boolean) a).booleanValue();
                }
                return z;
            } else if (Build.VERSION.SDK_INT != 18) {
                return false;
            } else {
                if (WebSettings.PluginState.ON == this.f33425b.getPluginState()) {
                    z = true;
                }
                return z;
            }
        } else {
            return this.f33424a.getPluginsEnabled();
        }
    }

    @Deprecated
    public synchronized String getPluginsPath() {
        if (this.f33426c && this.f33424a != null) {
            return this.f33424a.getPluginsPath();
        } else if (this.f33426c || this.f33425b == null) {
            return "";
        } else {
            if (Build.VERSION.SDK_INT > 17) {
                return "";
            }
            Object a = C4902i.m7520a(this.f33425b, "getPluginsPath");
            return a == null ? null : (String) a;
        }
    }

    public synchronized String getSansSerifFontFamily() {
        if (this.f33426c && this.f33424a != null) {
            return this.f33424a.getSansSerifFontFamily();
        } else if (this.f33426c || this.f33425b == null) {
            return "";
        } else {
            return this.f33425b.getSansSerifFontFamily();
        }
    }

    public boolean getSaveFormData() {
        android.webkit.WebSettings webSettings;
        IX5WebSettings iX5WebSettings;
        if (this.f33426c && (iX5WebSettings = this.f33424a) != null) {
            return iX5WebSettings.getSaveFormData();
        }
        if (this.f33426c || (webSettings = this.f33425b) == null) {
            return false;
        }
        return webSettings.getSaveFormData();
    }

    public boolean getSavePassword() {
        android.webkit.WebSettings webSettings;
        IX5WebSettings iX5WebSettings;
        if (this.f33426c && (iX5WebSettings = this.f33424a) != null) {
            return iX5WebSettings.getSavePassword();
        }
        if (this.f33426c || (webSettings = this.f33425b) == null) {
            return false;
        }
        return webSettings.getSavePassword();
    }

    public synchronized String getSerifFontFamily() {
        if (this.f33426c && this.f33424a != null) {
            return this.f33424a.getSerifFontFamily();
        } else if (this.f33426c || this.f33425b == null) {
            return "";
        } else {
            return this.f33425b.getSerifFontFamily();
        }
    }

    public synchronized String getStandardFontFamily() {
        if (this.f33426c && this.f33424a != null) {
            return this.f33424a.getStandardFontFamily();
        } else if (this.f33426c || this.f33425b == null) {
            return "";
        } else {
            return this.f33425b.getStandardFontFamily();
        }
    }

    public TextSize getTextSize() {
        android.webkit.WebSettings webSettings;
        String name;
        IX5WebSettings iX5WebSettings;
        if (this.f33426c && (iX5WebSettings = this.f33424a) != null) {
            name = iX5WebSettings.getTextSize().name();
        } else if (this.f33426c || (webSettings = this.f33425b) == null) {
            return null;
        } else {
            name = webSettings.getTextSize().name();
        }
        return TextSize.valueOf(name);
    }

    @TargetApi(14)
    public synchronized int getTextZoom() {
        if (this.f33426c && this.f33424a != null) {
            return this.f33424a.getTextZoom();
        } else if (this.f33426c || this.f33425b == null) {
            return 0;
        } else {
            if (Build.VERSION.SDK_INT < 14) {
                return 0;
            }
            try {
                return this.f33425b.getTextZoom();
            } catch (Exception unused) {
                Object a = C4902i.m7520a(this.f33425b, "getTextZoom");
                if (a == null) {
                    return 0;
                }
                return ((Integer) a).intValue();
            }
        }
    }

    @Deprecated
    public boolean getUseWebViewBackgroundForOverscrollBackground() {
        android.webkit.WebSettings webSettings;
        Object a;
        IX5WebSettings iX5WebSettings;
        if (this.f33426c && (iX5WebSettings = this.f33424a) != null) {
            return iX5WebSettings.getUseWebViewBackgroundForOverscrollBackground();
        }
        if (this.f33426c || (webSettings = this.f33425b) == null || (a = C4902i.m7520a(webSettings, "getUseWebViewBackgroundForOverscrollBackground")) == null) {
            return false;
        }
        return ((Boolean) a).booleanValue();
    }

    public synchronized boolean getUseWideViewPort() {
        if (this.f33426c && this.f33424a != null) {
            return this.f33424a.getUseWideViewPort();
        } else if (this.f33426c || this.f33425b == null) {
            return false;
        } else {
            return this.f33425b.getUseWideViewPort();
        }
    }

    @TargetApi(3)
    public String getUserAgentString() {
        android.webkit.WebSettings webSettings;
        IX5WebSettings iX5WebSettings;
        return (!this.f33426c || (iX5WebSettings = this.f33424a) == null) ? (this.f33426c || (webSettings = this.f33425b) == null) ? "" : webSettings.getUserAgentString() : iX5WebSettings.getUserAgentString();
    }

    @TargetApi(11)
    public void setAllowContentAccess(boolean z) {
        android.webkit.WebSettings webSettings;
        IX5WebSettings iX5WebSettings;
        if (this.f33426c && (iX5WebSettings = this.f33424a) != null) {
            iX5WebSettings.setAllowContentAccess(z);
        } else if (!this.f33426c && (webSettings = this.f33425b) != null && Build.VERSION.SDK_INT >= 11) {
            C4902i.m7518a(webSettings, "setAllowContentAccess", new Class[]{Boolean.TYPE}, Boolean.valueOf(z));
        }
    }

    @TargetApi(3)
    public void setAllowFileAccess(boolean z) {
        android.webkit.WebSettings webSettings;
        IX5WebSettings iX5WebSettings;
        if (this.f33426c && (iX5WebSettings = this.f33424a) != null) {
            iX5WebSettings.setAllowFileAccess(z);
        } else if (!this.f33426c && (webSettings = this.f33425b) != null) {
            webSettings.setAllowFileAccess(z);
        }
    }

    @TargetApi(16)
    public void setAllowFileAccessFromFileURLs(boolean z) {
        android.webkit.WebSettings webSettings;
        IX5WebSettings iX5WebSettings;
        if (this.f33426c && (iX5WebSettings = this.f33424a) != null) {
            iX5WebSettings.setAllowFileAccessFromFileURLs(z);
        } else if (!this.f33426c && (webSettings = this.f33425b) != null) {
            C4902i.m7518a(webSettings, "setAllowFileAccessFromFileURLs", new Class[]{Boolean.TYPE}, Boolean.valueOf(z));
        }
    }

    @TargetApi(16)
    public void setAllowUniversalAccessFromFileURLs(boolean z) {
        android.webkit.WebSettings webSettings;
        IX5WebSettings iX5WebSettings;
        if (this.f33426c && (iX5WebSettings = this.f33424a) != null) {
            iX5WebSettings.setAllowUniversalAccessFromFileURLs(z);
        } else if (!this.f33426c && (webSettings = this.f33425b) != null) {
            C4902i.m7518a(webSettings, "setAllowUniversalAccessFromFileURLs", new Class[]{Boolean.TYPE}, Boolean.valueOf(z));
        }
    }

    @TargetApi(7)
    public void setAppCacheEnabled(boolean z) {
        android.webkit.WebSettings webSettings;
        IX5WebSettings iX5WebSettings;
        if (this.f33426c && (iX5WebSettings = this.f33424a) != null) {
            iX5WebSettings.setAppCacheEnabled(z);
        } else if (!this.f33426c && (webSettings = this.f33425b) != null) {
            webSettings.setAppCacheEnabled(z);
        }
    }

    @TargetApi(7)
    public void setAppCacheMaxSize(long j) {
        android.webkit.WebSettings webSettings;
        IX5WebSettings iX5WebSettings;
        if (this.f33426c && (iX5WebSettings = this.f33424a) != null) {
            iX5WebSettings.setAppCacheMaxSize(j);
        } else if (!this.f33426c && (webSettings = this.f33425b) != null) {
            webSettings.setAppCacheMaxSize(j);
        }
    }

    @TargetApi(7)
    public void setAppCachePath(String str) {
        android.webkit.WebSettings webSettings;
        IX5WebSettings iX5WebSettings;
        if (this.f33426c && (iX5WebSettings = this.f33424a) != null) {
            iX5WebSettings.setAppCachePath(str);
        } else if (!this.f33426c && (webSettings = this.f33425b) != null) {
            webSettings.setAppCachePath(str);
        }
    }

    public void setBlockNetworkImage(boolean z) {
        android.webkit.WebSettings webSettings;
        IX5WebSettings iX5WebSettings;
        if (this.f33426c && (iX5WebSettings = this.f33424a) != null) {
            iX5WebSettings.setBlockNetworkImage(z);
        } else if (!this.f33426c && (webSettings = this.f33425b) != null) {
            webSettings.setBlockNetworkImage(z);
        }
    }

    @TargetApi(8)
    public synchronized void setBlockNetworkLoads(boolean z) {
        if (this.f33426c && this.f33424a != null) {
            this.f33424a.setBlockNetworkLoads(z);
        } else if (!this.f33426c && this.f33425b != null) {
            if (Build.VERSION.SDK_INT >= 8) {
                this.f33425b.setBlockNetworkLoads(z);
            }
        }
    }

    @TargetApi(3)
    public void setBuiltInZoomControls(boolean z) {
        android.webkit.WebSettings webSettings;
        IX5WebSettings iX5WebSettings;
        if (this.f33426c && (iX5WebSettings = this.f33424a) != null) {
            iX5WebSettings.setBuiltInZoomControls(z);
        } else if (!this.f33426c && (webSettings = this.f33425b) != null) {
            webSettings.setBuiltInZoomControls(z);
        }
    }

    public void setCacheMode(int i) {
        android.webkit.WebSettings webSettings;
        IX5WebSettings iX5WebSettings;
        if (this.f33426c && (iX5WebSettings = this.f33424a) != null) {
            iX5WebSettings.setCacheMode(i);
        } else if (!this.f33426c && (webSettings = this.f33425b) != null) {
            webSettings.setCacheMode(i);
        }
    }

    public synchronized void setCursiveFontFamily(String str) {
        if (this.f33426c && this.f33424a != null) {
            this.f33424a.setCursiveFontFamily(str);
        } else if (!this.f33426c && this.f33425b != null) {
            this.f33425b.setCursiveFontFamily(str);
        }
    }

    @TargetApi(5)
    public void setDatabaseEnabled(boolean z) {
        android.webkit.WebSettings webSettings;
        IX5WebSettings iX5WebSettings;
        if (this.f33426c && (iX5WebSettings = this.f33424a) != null) {
            iX5WebSettings.setDatabaseEnabled(z);
        } else if (!this.f33426c && (webSettings = this.f33425b) != null) {
            webSettings.setDatabaseEnabled(z);
        }
    }

    @TargetApi(5)
    @Deprecated
    public void setDatabasePath(String str) {
        android.webkit.WebSettings webSettings;
        IX5WebSettings iX5WebSettings;
        if (this.f33426c && (iX5WebSettings = this.f33424a) != null) {
            iX5WebSettings.setDatabasePath(str);
        } else if (!this.f33426c && (webSettings = this.f33425b) != null) {
            C4902i.m7518a(webSettings, "setDatabasePath", new Class[]{String.class}, str);
        }
    }

    public synchronized void setDefaultFixedFontSize(int i) {
        if (this.f33426c && this.f33424a != null) {
            this.f33424a.setDefaultFixedFontSize(i);
        } else if (!this.f33426c && this.f33425b != null) {
            this.f33425b.setDefaultFixedFontSize(i);
        }
    }

    public synchronized void setDefaultFontSize(int i) {
        if (this.f33426c && this.f33424a != null) {
            this.f33424a.setDefaultFontSize(i);
        } else if (!this.f33426c && this.f33425b != null) {
            this.f33425b.setDefaultFontSize(i);
        }
    }

    public synchronized void setDefaultTextEncodingName(String str) {
        if (this.f33426c && this.f33424a != null) {
            this.f33424a.setDefaultTextEncodingName(str);
        } else if (!this.f33426c && this.f33425b != null) {
            this.f33425b.setDefaultTextEncodingName(str);
        }
    }

    @TargetApi(7)
    public void setDefaultZoom(ZoomDensity zoomDensity) {
        android.webkit.WebSettings webSettings;
        IX5WebSettings iX5WebSettings;
        if (this.f33426c && (iX5WebSettings = this.f33424a) != null) {
            iX5WebSettings.setDefaultZoom(IX5WebSettings.ZoomDensity.valueOf(zoomDensity.name()));
        } else if (!this.f33426c && (webSettings = this.f33425b) != null) {
            webSettings.setDefaultZoom(WebSettings.ZoomDensity.valueOf(zoomDensity.name()));
        }
    }

    @TargetApi(11)
    public void setDisplayZoomControls(boolean z) {
        android.webkit.WebSettings webSettings;
        IX5WebSettings iX5WebSettings;
        if (this.f33426c && (iX5WebSettings = this.f33424a) != null) {
            iX5WebSettings.setDisplayZoomControls(z);
        } else if (!this.f33426c && (webSettings = this.f33425b) != null && Build.VERSION.SDK_INT >= 11) {
            C4902i.m7518a(webSettings, "setDisplayZoomControls", new Class[]{Boolean.TYPE}, Boolean.valueOf(z));
        }
    }

    @TargetApi(7)
    public void setDomStorageEnabled(boolean z) {
        android.webkit.WebSettings webSettings;
        IX5WebSettings iX5WebSettings;
        if (this.f33426c && (iX5WebSettings = this.f33424a) != null) {
            iX5WebSettings.setDomStorageEnabled(z);
        } else if (!this.f33426c && (webSettings = this.f33425b) != null) {
            webSettings.setDomStorageEnabled(z);
        }
    }

    @TargetApi(11)
    @Deprecated
    public void setEnableSmoothTransition(boolean z) {
        android.webkit.WebSettings webSettings;
        IX5WebSettings iX5WebSettings;
        if (this.f33426c && (iX5WebSettings = this.f33424a) != null) {
            iX5WebSettings.setEnableSmoothTransition(z);
        } else if (!this.f33426c && (webSettings = this.f33425b) != null && Build.VERSION.SDK_INT >= 11) {
            C4902i.m7518a(webSettings, "setEnableSmoothTransition", new Class[]{Boolean.TYPE}, Boolean.valueOf(z));
        }
    }

    public synchronized void setFantasyFontFamily(String str) {
        if (this.f33426c && this.f33424a != null) {
            this.f33424a.setFantasyFontFamily(str);
        } else if (!this.f33426c && this.f33425b != null) {
            this.f33425b.setFantasyFontFamily(str);
        }
    }

    public synchronized void setFixedFontFamily(String str) {
        if (this.f33426c && this.f33424a != null) {
            this.f33424a.setFixedFontFamily(str);
        } else if (!this.f33426c && this.f33425b != null) {
            this.f33425b.setFixedFontFamily(str);
        }
    }

    @TargetApi(5)
    public void setGeolocationDatabasePath(String str) {
        android.webkit.WebSettings webSettings;
        IX5WebSettings iX5WebSettings;
        if (this.f33426c && (iX5WebSettings = this.f33424a) != null) {
            iX5WebSettings.setGeolocationDatabasePath(str);
        } else if (!this.f33426c && (webSettings = this.f33425b) != null) {
            webSettings.setGeolocationDatabasePath(str);
        }
    }

    @TargetApi(5)
    public void setGeolocationEnabled(boolean z) {
        android.webkit.WebSettings webSettings;
        IX5WebSettings iX5WebSettings;
        if (this.f33426c && (iX5WebSettings = this.f33424a) != null) {
            iX5WebSettings.setGeolocationEnabled(z);
        } else if (!this.f33426c && (webSettings = this.f33425b) != null) {
            webSettings.setGeolocationEnabled(z);
        }
    }

    public synchronized void setJavaScriptCanOpenWindowsAutomatically(boolean z) {
        if (this.f33426c && this.f33424a != null) {
            this.f33424a.setJavaScriptCanOpenWindowsAutomatically(z);
        } else if (!this.f33426c && this.f33425b != null) {
            this.f33425b.setJavaScriptCanOpenWindowsAutomatically(z);
        }
    }

    @Deprecated
    public void setJavaScriptEnabled(boolean z) {
        try {
            if (this.f33426c && this.f33424a != null) {
                this.f33424a.setJavaScriptEnabled(z);
            } else if (!this.f33426c && this.f33425b != null) {
                this.f33425b.setJavaScriptEnabled(z);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public void setLayoutAlgorithm(LayoutAlgorithm layoutAlgorithm) {
        android.webkit.WebSettings webSettings;
        IX5WebSettings iX5WebSettings;
        if (this.f33426c && (iX5WebSettings = this.f33424a) != null) {
            iX5WebSettings.setLayoutAlgorithm(IX5WebSettings.LayoutAlgorithm.valueOf(layoutAlgorithm.name()));
        } else if (!this.f33426c && (webSettings = this.f33425b) != null) {
            webSettings.setLayoutAlgorithm(WebSettings.LayoutAlgorithm.valueOf(layoutAlgorithm.name()));
        }
    }

    public void setLightTouchEnabled(boolean z) {
        android.webkit.WebSettings webSettings;
        IX5WebSettings iX5WebSettings;
        if (this.f33426c && (iX5WebSettings = this.f33424a) != null) {
            iX5WebSettings.setLightTouchEnabled(z);
        } else if (!this.f33426c && (webSettings = this.f33425b) != null) {
            webSettings.setLightTouchEnabled(z);
        }
    }

    @TargetApi(7)
    public void setLoadWithOverviewMode(boolean z) {
        android.webkit.WebSettings webSettings;
        IX5WebSettings iX5WebSettings;
        if (this.f33426c && (iX5WebSettings = this.f33424a) != null) {
            iX5WebSettings.setLoadWithOverviewMode(z);
        } else if (!this.f33426c && (webSettings = this.f33425b) != null) {
            webSettings.setLoadWithOverviewMode(z);
        }
    }

    public void setLoadsImagesAutomatically(boolean z) {
        android.webkit.WebSettings webSettings;
        IX5WebSettings iX5WebSettings;
        if (this.f33426c && (iX5WebSettings = this.f33424a) != null) {
            iX5WebSettings.setLoadsImagesAutomatically(z);
        } else if (!this.f33426c && (webSettings = this.f33425b) != null) {
            webSettings.setLoadsImagesAutomatically(z);
        }
    }

    @TargetApi(17)
    public void setMediaPlaybackRequiresUserGesture(boolean z) {
        android.webkit.WebSettings webSettings;
        IX5WebSettings iX5WebSettings;
        if (this.f33426c && (iX5WebSettings = this.f33424a) != null) {
            iX5WebSettings.setMediaPlaybackRequiresUserGesture(z);
        } else if (!this.f33426c && (webSettings = this.f33425b) != null && Build.VERSION.SDK_INT >= 17) {
            C4902i.m7518a(webSettings, "setMediaPlaybackRequiresUserGesture", new Class[]{Boolean.TYPE}, Boolean.valueOf(z));
        }
    }

    public synchronized void setMinimumFontSize(int i) {
        if (this.f33426c && this.f33424a != null) {
            this.f33424a.setMinimumFontSize(i);
        } else if (!this.f33426c && this.f33425b != null) {
            this.f33425b.setMinimumFontSize(i);
        }
    }

    public synchronized void setMinimumLogicalFontSize(int i) {
        if (this.f33426c && this.f33424a != null) {
            this.f33424a.setMinimumLogicalFontSize(i);
        } else if (!this.f33426c && this.f33425b != null) {
            this.f33425b.setMinimumLogicalFontSize(i);
        }
    }

    @TargetApi(21)
    public void setMixedContentMode(int i) {
        android.webkit.WebSettings webSettings;
        if ((!this.f33426c || this.f33424a == null) && !this.f33426c && (webSettings = this.f33425b) != null && Build.VERSION.SDK_INT >= 21) {
            C4902i.m7518a(webSettings, "setMixedContentMode", new Class[]{Integer.TYPE}, Integer.valueOf(i));
        }
    }

    public void setNavDump(boolean z) {
        android.webkit.WebSettings webSettings;
        IX5WebSettings iX5WebSettings;
        if (this.f33426c && (iX5WebSettings = this.f33424a) != null) {
            iX5WebSettings.setNavDump(z);
        } else if (!this.f33426c && (webSettings = this.f33425b) != null) {
            C4902i.m7518a(webSettings, "setNavDump", new Class[]{Boolean.TYPE}, Boolean.valueOf(z));
        }
    }

    public void setNeedInitialFocus(boolean z) {
        android.webkit.WebSettings webSettings;
        IX5WebSettings iX5WebSettings;
        if (this.f33426c && (iX5WebSettings = this.f33424a) != null) {
            iX5WebSettings.setNeedInitialFocus(z);
        } else if (!this.f33426c && (webSettings = this.f33425b) != null) {
            webSettings.setNeedInitialFocus(z);
        }
    }

    @TargetApi(8)
    @Deprecated
    public synchronized void setPluginState(PluginState pluginState) {
        if (this.f33426c && this.f33424a != null) {
            this.f33424a.setPluginState(IX5WebSettings.PluginState.valueOf(pluginState.name()));
        } else if (!this.f33426c && this.f33425b != null) {
            if (Build.VERSION.SDK_INT >= 8) {
                C4902i.m7518a(this.f33425b, "setPluginState", new Class[]{WebSettings.PluginState.class}, WebSettings.PluginState.valueOf(pluginState.name()));
            }
        }
    }

    @Deprecated
    public void setPluginsEnabled(boolean z) {
        android.webkit.WebSettings webSettings;
        IX5WebSettings iX5WebSettings;
        if (this.f33426c && (iX5WebSettings = this.f33424a) != null) {
            iX5WebSettings.setPluginsEnabled(z);
        } else if (!this.f33426c && (webSettings = this.f33425b) != null) {
            C4902i.m7518a(webSettings, "setPluginsEnabled", new Class[]{Boolean.TYPE}, Boolean.valueOf(z));
        }
    }

    @Deprecated
    public synchronized void setPluginsPath(String str) {
        if (this.f33426c && this.f33424a != null) {
            this.f33424a.setPluginsPath(str);
        } else if (!this.f33426c && this.f33425b != null) {
            C4902i.m7518a(this.f33425b, "setPluginsPath", new Class[]{String.class}, str);
        }
    }

    public void setRenderPriority(RenderPriority renderPriority) {
        android.webkit.WebSettings webSettings;
        IX5WebSettings iX5WebSettings;
        if (this.f33426c && (iX5WebSettings = this.f33424a) != null) {
            iX5WebSettings.setRenderPriority(IX5WebSettings.RenderPriority.valueOf(renderPriority.name()));
        } else if (!this.f33426c && (webSettings = this.f33425b) != null) {
            webSettings.setRenderPriority(WebSettings.RenderPriority.valueOf(renderPriority.name()));
        }
    }

    public synchronized void setSansSerifFontFamily(String str) {
        if (this.f33426c && this.f33424a != null) {
            this.f33424a.setSansSerifFontFamily(str);
        } else if (!this.f33426c && this.f33425b != null) {
            this.f33425b.setSansSerifFontFamily(str);
        }
    }

    public void setSaveFormData(boolean z) {
        android.webkit.WebSettings webSettings;
        IX5WebSettings iX5WebSettings;
        if (this.f33426c && (iX5WebSettings = this.f33424a) != null) {
            iX5WebSettings.setSaveFormData(z);
        } else if (!this.f33426c && (webSettings = this.f33425b) != null) {
            webSettings.setSaveFormData(z);
        }
    }

    public void setSavePassword(boolean z) {
        android.webkit.WebSettings webSettings;
        IX5WebSettings iX5WebSettings;
        if (this.f33426c && (iX5WebSettings = this.f33424a) != null) {
            iX5WebSettings.setSavePassword(z);
        } else if (!this.f33426c && (webSettings = this.f33425b) != null) {
            webSettings.setSavePassword(z);
        }
    }

    public synchronized void setSerifFontFamily(String str) {
        if (this.f33426c && this.f33424a != null) {
            this.f33424a.setSerifFontFamily(str);
        } else if (!this.f33426c && this.f33425b != null) {
            this.f33425b.setSerifFontFamily(str);
        }
    }

    public synchronized void setStandardFontFamily(String str) {
        if (this.f33426c && this.f33424a != null) {
            this.f33424a.setStandardFontFamily(str);
        } else if (!this.f33426c && this.f33425b != null) {
            this.f33425b.setStandardFontFamily(str);
        }
    }

    public void setSupportMultipleWindows(boolean z) {
        android.webkit.WebSettings webSettings;
        IX5WebSettings iX5WebSettings;
        if (this.f33426c && (iX5WebSettings = this.f33424a) != null) {
            iX5WebSettings.setSupportMultipleWindows(z);
        } else if (!this.f33426c && (webSettings = this.f33425b) != null) {
            webSettings.setSupportMultipleWindows(z);
        }
    }

    public void setSupportZoom(boolean z) {
        android.webkit.WebSettings webSettings;
        IX5WebSettings iX5WebSettings;
        if (this.f33426c && (iX5WebSettings = this.f33424a) != null) {
            iX5WebSettings.setSupportZoom(z);
        } else if (!this.f33426c && (webSettings = this.f33425b) != null) {
            webSettings.setSupportZoom(z);
        }
    }

    public void setTextSize(TextSize textSize) {
        android.webkit.WebSettings webSettings;
        IX5WebSettings iX5WebSettings;
        if (this.f33426c && (iX5WebSettings = this.f33424a) != null) {
            iX5WebSettings.setTextSize(IX5WebSettings.TextSize.valueOf(textSize.name()));
        } else if (!this.f33426c && (webSettings = this.f33425b) != null) {
            webSettings.setTextSize(WebSettings.TextSize.valueOf(textSize.name()));
        }
    }

    @TargetApi(14)
    public synchronized void setTextZoom(int i) {
        if (this.f33426c && this.f33424a != null) {
            this.f33424a.setTextZoom(i);
        } else if (!this.f33426c && this.f33425b != null) {
            if (Build.VERSION.SDK_INT >= 14) {
                try {
                    this.f33425b.setTextZoom(i);
                } catch (Exception unused) {
                    C4902i.m7518a(this.f33425b, "setTextZoom", new Class[]{Integer.TYPE}, Integer.valueOf(i));
                }
            }
        }
    }

    @Deprecated
    public void setUseWebViewBackgroundForOverscrollBackground(boolean z) {
        android.webkit.WebSettings webSettings;
        IX5WebSettings iX5WebSettings;
        if (this.f33426c && (iX5WebSettings = this.f33424a) != null) {
            iX5WebSettings.setUseWebViewBackgroundForOverscrollBackground(z);
        } else if (!this.f33426c && (webSettings = this.f33425b) != null) {
            C4902i.m7518a(webSettings, "setUseWebViewBackgroundForOverscrollBackground", new Class[]{Boolean.TYPE}, Boolean.valueOf(z));
        }
    }

    public void setUseWideViewPort(boolean z) {
        android.webkit.WebSettings webSettings;
        IX5WebSettings iX5WebSettings;
        if (this.f33426c && (iX5WebSettings = this.f33424a) != null) {
            iX5WebSettings.setUseWideViewPort(z);
        } else if (!this.f33426c && (webSettings = this.f33425b) != null) {
            webSettings.setUseWideViewPort(z);
        }
    }

    public void setUserAgent(String str) {
        android.webkit.WebSettings webSettings;
        IX5WebSettings iX5WebSettings;
        if (this.f33426c && (iX5WebSettings = this.f33424a) != null) {
            iX5WebSettings.setUserAgent(str);
        } else if (!this.f33426c && (webSettings = this.f33425b) != null) {
            webSettings.setUserAgentString(str);
        }
    }

    @TargetApi(3)
    public void setUserAgentString(String str) {
        android.webkit.WebSettings webSettings;
        IX5WebSettings iX5WebSettings;
        if (this.f33426c && (iX5WebSettings = this.f33424a) != null) {
            iX5WebSettings.setUserAgentString(str);
        } else if (!this.f33426c && (webSettings = this.f33425b) != null) {
            webSettings.setUserAgentString(str);
        }
    }

    public synchronized boolean supportMultipleWindows() {
        if (this.f33426c && this.f33424a != null) {
            return this.f33424a.supportMultipleWindows();
        } else if (this.f33426c || this.f33425b == null) {
            return false;
        } else {
            return this.f33425b.supportMultipleWindows();
        }
    }

    public boolean supportZoom() {
        android.webkit.WebSettings webSettings;
        IX5WebSettings iX5WebSettings;
        if (this.f33426c && (iX5WebSettings = this.f33424a) != null) {
            return iX5WebSettings.supportZoom();
        }
        if (this.f33426c || (webSettings = this.f33425b) == null) {
            return false;
        }
        return webSettings.supportZoom();
    }
}
