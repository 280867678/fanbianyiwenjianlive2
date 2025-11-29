package com.amazonaws.regions;

import com.amazonaws.SDKGlobalConfiguration;
import com.amazonaws.logging.Log;
import com.amazonaws.logging.LogFactory;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.net.URI;
import java.util.LinkedList;
import java.util.List;

public class RegionUtils {
    private static final Log log = LogFactory.getLog("com.amazonaws.request");
    private static List<Region> regions;

    public static synchronized List<Region> getRegions() {
        List<Region> list;
        synchronized (RegionUtils.class) {
            if (regions == null) {
                init();
            }
            list = regions;
        }
        return list;
    }

    public static synchronized List<Region> getRegionsForService(String str) {
        List<Region> linkedList;
        synchronized (RegionUtils.class) {
            linkedList = new LinkedList();
            for (Region region : getRegions()) {
                if (region.isServiceSupported(str)) {
                    linkedList.add(region);
                }
            }
        }
        return linkedList;
    }

    public static Region getRegion(String str) {
        for (Region region : getRegions()) {
            if (region.getName().equals(str)) {
                return region;
            }
        }
        return null;
    }

    public static Region getRegionByEndpoint(String str) {
        String host = getUriByEndpoint(str).getHost();
        for (Region region : getRegions()) {
            for (String uriByEndpoint : region.getServiceEndpoints().values()) {
                if (getUriByEndpoint(uriByEndpoint).getHost().equals(host)) {
                    return region;
                }
            }
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("No region found with any service for endpoint ");
        stringBuilder.append(str);
        throw new IllegalArgumentException(stringBuilder.toString());
    }

    public static synchronized void init() {
        synchronized (RegionUtils.class) {
            if (System.getProperty(SDKGlobalConfiguration.REGIONS_FILE_OVERRIDE_SYSTEM_PROPERTY) != null) {
                try {
                    loadRegionsFromOverrideFile();
                } catch (Throwable e) {
                    throw new RuntimeException("Couldn't find regions override file specified", e);
                }
            }
            if (regions == null) {
                initSDKRegions();
            }
            if (regions != null) {
            } else {
                throw new RuntimeException("Failed to initialize the regions.");
            }
        }
    }

    private static void loadRegionsFromOverrideFile() throws FileNotFoundException {
        String property = System.getProperty(SDKGlobalConfiguration.REGIONS_FILE_OVERRIDE_SYSTEM_PROPERTY);
        if (log.isDebugEnabled()) {
            Log log = log;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Using local override of the regions file (");
            stringBuilder.append(property);
            stringBuilder.append(") to initiate regions data...");
            log.debug(stringBuilder.toString());
        }
        initRegions(new FileInputStream(new File(property)));
    }

    private static void initRegions(InputStream inputStream) {
        try {
            regions = new RegionMetadataParser().parseRegionMetadata(inputStream);
        } catch (InputStream inputStream2) {
            log.warn("Failed to parse regional endpoints", inputStream2);
        }
    }

    private static void initSDKRegions() {
        if (log.isDebugEnabled()) {
            log.debug("Initializing the regions with default regions");
        }
        regions = RegionDefaults.getRegions();
    }

    private static URI getUriByEndpoint(String str) {
        StringBuilder stringBuilder;
        try {
            URI uri = new URI(str);
            if (uri.getHost() != null) {
                return uri;
            }
            stringBuilder = new StringBuilder();
            stringBuilder.append("http://");
            stringBuilder.append(str);
            return new URI(stringBuilder.toString());
        } catch (String str2) {
            stringBuilder = new StringBuilder();
            stringBuilder.append("Unable to parse service endpoint: ");
            stringBuilder.append(str2.getMessage());
            throw new RuntimeException(stringBuilder.toString());
        }
    }
}
