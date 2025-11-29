package com.amazonaws.util;

import com.amazonaws.internal.config.HostRegexToRegionMapping;
import com.amazonaws.internal.config.InternalConfig;
import com.amazonaws.logging.LogFactory;
import java.net.InetAddress;
import java.net.URI;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes2.dex */
public class AwsHostNameUtils {

    /* renamed from: a */
    private static final Pattern f9120a = Pattern.compile("^(?:.+\\.)?s3[.-]([a-z0-9-]+)$");

    @Deprecated
    /* renamed from: a */
    public static String m61990a(URI uri) {
        return m61991a(uri.getHost(), null);
    }

    /* renamed from: a */
    public static String m61991a(String str, String str2) {
        if (str != null) {
            String b = m61989b(str);
            if (b != null) {
                return b;
            }
            if (str.endsWith(".amazonaws.com")) {
                return m61992a(str.substring(0, str.length() - 14));
            }
            if (str.endsWith(".amazonaws.com.cn")) {
                return m61992a(str.substring(0, str.length() - 17));
            }
            if (str2 == null) {
                return "us-east-1";
            }
            Matcher matcher = Pattern.compile("^(?:.+\\.)?" + Pattern.quote(str2) + "[.-]([a-z0-9-]+)\\.").matcher(str);
            return matcher.find() ? matcher.group(1) : "us-east-1";
        }
        throw new IllegalArgumentException("hostname cannot be null");
    }

    /* renamed from: a */
    private static String m61992a(String str) {
        Matcher matcher = f9120a.matcher(str);
        if (matcher.matches()) {
            return matcher.group(1);
        }
        int lastIndexOf = str.lastIndexOf(46);
        if (lastIndexOf == -1) {
            return "us-east-1";
        }
        String substring = str.substring(lastIndexOf + 1);
        return "us-gov".equals(substring) ? "us-gov-west-1" : substring;
    }

    /* renamed from: b */
    private static String m61989b(String str) {
        for (HostRegexToRegionMapping hostRegexToRegionMapping : InternalConfig.Factory.m65882a().m65893a()) {
            if (str.matches(hostRegexToRegionMapping.m65896a())) {
                return hostRegexToRegionMapping.m65895b();
            }
        }
        return null;
    }

    @Deprecated
    /* renamed from: b */
    public static String m61988b(URI uri) {
        String host = uri.getHost();
        if (host.endsWith(".amazonaws.com")) {
            String substring = host.substring(0, host.indexOf(".amazonaws.com"));
            return (substring.endsWith(".s3") || f9120a.matcher(substring).matches()) ? "s3" : substring.indexOf(46) == -1 ? substring : substring.substring(0, substring.indexOf(46));
        }
        throw new IllegalArgumentException("Cannot parse a service name from an unrecognized endpoint (" + host + ").");
    }

    /* renamed from: a */
    public static String m61993a() {
        try {
            return InetAddress.getLocalHost().getHostName();
        } catch (Exception e) {
            LogFactory.m65837a(AwsHostNameUtils.class).mo65849b("Failed to determine the local hostname; fall back to use \"localhost\".", e);
            return "localhost";
        }
    }
}
