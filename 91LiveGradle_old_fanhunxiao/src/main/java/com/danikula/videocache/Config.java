package com.danikula.videocache;

import com.danikula.videocache.file.DiskUsage;
import com.danikula.videocache.file.FileNameGenerator;
import com.danikula.videocache.headers.HeaderInjector;
import com.danikula.videocache.sourcestorage.SourceInfoStorage;
import java.io.File;

public class Config {
    public File cacheRoot;
    public String cdnUrl;
    public final DiskUsage diskUsage;
    public final HeaderInjector headerInjector;
    public final SourceInfoStorage sourceInfoStorage;

    Config(File file, FileNameGenerator fileNameGenerator, DiskUsage diskUsage2, SourceInfoStorage sourceInfoStorage2, HeaderInjector headerInjector2, String str, String str2) {
        this.cacheRoot = file;
        this.diskUsage = diskUsage2;
        this.sourceInfoStorage = sourceInfoStorage2;
        this.headerInjector = headerInjector2;
        this.cdnUrl = str;
    }
}
