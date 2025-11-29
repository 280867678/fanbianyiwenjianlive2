package com.amazonaws.util.json;

import java.io.IOException;

/* loaded from: classes.dex */
public interface AwsJsonReader {
    String a() throws IOException;

    void b() throws IOException;

    boolean c() throws IOException;

    void close() throws IOException;

    String d() throws IOException;

    void e() throws IOException;

    void f() throws IOException;

    boolean hasNext() throws IOException;

    AwsJsonToken peek() throws IOException;
}
