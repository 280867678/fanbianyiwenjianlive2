package org.eclipse.jetty.util.resource;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.StringTokenizer;
import okhttp3.HttpUrl;

public class ResourceCollection extends Resource {
    private Resource[] _resources;

    public boolean isContainedIn(Resource resource) throws MalformedURLException {
        return false;
    }

    public long length() {
        return -1;
    }

    public ResourceCollection() {
        this._resources = new Resource[0];
    }

    public ResourceCollection(Resource... resourceArr) {
        List arrayList = new ArrayList();
        int i = 0;
        for (Object obj : resourceArr) {
            if (obj != null) {
                if (obj instanceof ResourceCollection) {
                    for (Object add : ((ResourceCollection) obj).getResources()) {
                        arrayList.add(add);
                    }
                } else {
                    arrayList.add(obj);
                }
            }
        }
        this._resources = (Resource[]) arrayList.toArray(new Resource[arrayList.size()]);
        resourceArr = this._resources;
        int length = resourceArr.length;
        while (i < length) {
            Resource resource = resourceArr[i];
            if (resource.exists() && resource.isDirectory()) {
                i++;
            } else {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(resource);
                stringBuilder.append(" is not an existing directory.");
                throw new IllegalArgumentException(stringBuilder.toString());
            }
        }
    }

    public ResourceCollection(String[] strArr) {
        this._resources = new Resource[strArr.length];
        int i = 0;
        while (i < strArr.length) {
            try {
                this._resources[i] = Resource.newResource(strArr[i]);
                if (this._resources[i].exists() && this._resources[i].isDirectory()) {
                    i++;
                } else {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append(this._resources[i]);
                    stringBuilder.append(" is not an existing directory.");
                    throw new IllegalArgumentException(stringBuilder.toString());
                }
            } catch (String[] strArr2) {
                throw strArr2;
            } catch (String[] strArr22) {
                throw new RuntimeException(strArr22);
            }
        }
    }

    public ResourceCollection(String str) {
        setResourcesAsCSV(str);
    }

    public Resource[] getResources() {
        return this._resources;
    }

    public void setResources(Resource[] resourceArr) {
        if (resourceArr == null) {
            resourceArr = new Resource[null];
        }
        this._resources = resourceArr;
    }

    public void setResourcesAsCSV(String str) {
        StringTokenizer stringTokenizer = new StringTokenizer(str, ",;");
        str = stringTokenizer.countTokens();
        if (str != null) {
            this._resources = new Resource[str];
            str = null;
            while (stringTokenizer.hasMoreTokens()) {
                try {
                    this._resources[str] = Resource.newResource(stringTokenizer.nextToken().trim());
                    if (this._resources[str].exists() && this._resources[str].isDirectory()) {
                        str++;
                    } else {
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append(this._resources[str]);
                        stringBuilder.append(" is not an existing directory.");
                        throw new IllegalArgumentException(stringBuilder.toString());
                    }
                } catch (String str2) {
                    throw new RuntimeException(str2);
                }
            }
            return;
        }
        throw new IllegalArgumentException("ResourceCollection@setResourcesAsCSV(String)  argument must be a string containing one or more comma-separated resource strings.");
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public org.eclipse.jetty.util.resource.Resource addPath(java.lang.String r7) throws java.io.IOException, java.net.MalformedURLException {
        /*
        r6 = this;
        r0 = r6._resources;
        if (r0 == 0) goto L_0x007e;
    L_0x0004:
        if (r7 == 0) goto L_0x0078;
    L_0x0006:
        r0 = r7.length();
        if (r0 == 0) goto L_0x0077;
    L_0x000c:
        r0 = "/";
        r0 = r0.equals(r7);
        if (r0 == 0) goto L_0x0015;
    L_0x0014:
        goto L_0x0077;
    L_0x0015:
        r0 = 0;
        r1 = 0;
        r2 = r1;
    L_0x0018:
        r3 = r6._resources;
        r4 = r3.length;
        if (r0 >= r4) goto L_0x0034;
    L_0x001d:
        r2 = r3[r0];
        r2 = r2.addPath(r7);
        r3 = r2.exists();
        if (r3 == 0) goto L_0x0031;
    L_0x0029:
        r3 = r2.isDirectory();
        if (r3 == 0) goto L_0x0030;
    L_0x002f:
        goto L_0x0034;
    L_0x0030:
        return r2;
    L_0x0031:
        r0 = r0 + 1;
        goto L_0x0018;
    L_0x0034:
        r0 = r0 + 1;
        r3 = r1;
    L_0x0037:
        r4 = r6._resources;
        r5 = r4.length;
        if (r0 >= r5) goto L_0x005f;
    L_0x003c:
        r4 = r4[r0];
        r4 = r4.addPath(r7);
        r5 = r4.exists();
        if (r5 == 0) goto L_0x005c;
    L_0x0048:
        r5 = r4.isDirectory();
        if (r5 == 0) goto L_0x005c;
    L_0x004e:
        if (r2 == 0) goto L_0x0059;
    L_0x0050:
        r3 = new java.util.ArrayList;
        r3.<init>();
        r3.add(r2);
        r2 = r1;
    L_0x0059:
        r3.add(r4);
    L_0x005c:
        r0 = r0 + 1;
        goto L_0x0037;
    L_0x005f:
        if (r2 == 0) goto L_0x0062;
    L_0x0061:
        return r2;
    L_0x0062:
        if (r3 == 0) goto L_0x0076;
    L_0x0064:
        r7 = new org.eclipse.jetty.util.resource.ResourceCollection;
        r0 = r3.size();
        r0 = new org.eclipse.jetty.util.resource.Resource[r0];
        r0 = r3.toArray(r0);
        r0 = (org.eclipse.jetty.util.resource.Resource[]) r0;
        r7.<init>(r0);
        return r7;
    L_0x0076:
        return r1;
    L_0x0077:
        return r6;
    L_0x0078:
        r7 = new java.net.MalformedURLException;
        r7.<init>();
        throw r7;
    L_0x007e:
        r7 = new java.lang.IllegalStateException;
        r0 = "*resources* not set.";
        r7.<init>(r0);
        goto L_0x0087;
    L_0x0086:
        throw r7;
    L_0x0087:
        goto L_0x0086;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.eclipse.jetty.util.resource.ResourceCollection.addPath(java.lang.String):org.eclipse.jetty.util.resource.Resource");
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    protected java.lang.Object findResource(java.lang.String r7) throws java.io.IOException, java.net.MalformedURLException {
        /*
        r6 = this;
        r0 = 0;
        r1 = 0;
        r2 = r0;
    L_0x0003:
        r3 = r6._resources;
        r4 = r3.length;
        if (r1 >= r4) goto L_0x001f;
    L_0x0008:
        r2 = r3[r1];
        r2 = r2.addPath(r7);
        r3 = r2.exists();
        if (r3 == 0) goto L_0x001c;
    L_0x0014:
        r3 = r2.isDirectory();
        if (r3 == 0) goto L_0x001b;
    L_0x001a:
        goto L_0x001f;
    L_0x001b:
        return r2;
    L_0x001c:
        r1 = r1 + 1;
        goto L_0x0003;
    L_0x001f:
        r1 = r1 + 1;
        r3 = r0;
    L_0x0022:
        r4 = r6._resources;
        r5 = r4.length;
        if (r1 >= r5) goto L_0x0049;
    L_0x0027:
        r4 = r4[r1];
        r4 = r4.addPath(r7);
        r5 = r4.exists();
        if (r5 == 0) goto L_0x0046;
    L_0x0033:
        r5 = r4.isDirectory();
        if (r5 == 0) goto L_0x0046;
    L_0x0039:
        if (r2 == 0) goto L_0x0043;
    L_0x003b:
        r3 = new java.util.ArrayList;
        r3.<init>();
        r3.add(r2);
    L_0x0043:
        r3.add(r4);
    L_0x0046:
        r1 = r1 + 1;
        goto L_0x0022;
    L_0x0049:
        if (r2 == 0) goto L_0x004c;
    L_0x004b:
        return r2;
    L_0x004c:
        if (r3 == 0) goto L_0x004f;
    L_0x004e:
        return r3;
    L_0x004f:
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.eclipse.jetty.util.resource.ResourceCollection.findResource(java.lang.String):java.lang.Object");
    }

    public boolean delete() throws SecurityException {
        throw new UnsupportedOperationException();
    }

    public boolean exists() {
        if (this._resources != null) {
            return true;
        }
        throw new IllegalStateException("*resources* not set.");
    }

    public File getFile() throws IOException {
        Resource[] resourceArr = this._resources;
        if (resourceArr != null) {
            for (Resource file : resourceArr) {
                File file2 = file.getFile();
                if (file2 != null) {
                    return file2;
                }
            }
            return null;
        }
        throw new IllegalStateException("*resources* not set.");
    }

    public InputStream getInputStream() throws IOException {
        Resource[] resourceArr = this._resources;
        if (resourceArr != null) {
            for (Resource inputStream : resourceArr) {
                InputStream inputStream2 = inputStream.getInputStream();
                if (inputStream2 != null) {
                    return inputStream2;
                }
            }
            return null;
        }
        throw new IllegalStateException("*resources* not set.");
    }

    public String getName() {
        Resource[] resourceArr = this._resources;
        if (resourceArr != null) {
            for (Resource name : resourceArr) {
                String name2 = name.getName();
                if (name2 != null) {
                    return name2;
                }
            }
            return null;
        }
        throw new IllegalStateException("*resources* not set.");
    }

    public OutputStream getOutputStream() throws IOException, SecurityException {
        Resource[] resourceArr = this._resources;
        if (resourceArr != null) {
            for (Resource outputStream : resourceArr) {
                OutputStream outputStream2 = outputStream.getOutputStream();
                if (outputStream2 != null) {
                    return outputStream2;
                }
            }
            return null;
        }
        throw new IllegalStateException("*resources* not set.");
    }

    public URL getURL() {
        Resource[] resourceArr = this._resources;
        if (resourceArr != null) {
            for (Resource url : resourceArr) {
                URL url2 = url.getURL();
                if (url2 != null) {
                    return url2;
                }
            }
            return null;
        }
        throw new IllegalStateException("*resources* not set.");
    }

    public boolean isDirectory() {
        if (this._resources != null) {
            return true;
        }
        throw new IllegalStateException("*resources* not set.");
    }

    public long lastModified() {
        Resource[] resourceArr = this._resources;
        if (resourceArr != null) {
            for (Resource lastModified : resourceArr) {
                long lastModified2 = lastModified.lastModified();
                if (lastModified2 != -1) {
                    return lastModified2;
                }
            }
            return -1;
        }
        throw new IllegalStateException("*resources* not set.");
    }

    public String[] list() {
        if (this._resources != null) {
            HashSet hashSet = new HashSet();
            for (Resource list : this._resources) {
                for (Object add : list.list()) {
                    hashSet.add(add);
                }
            }
            String[] strArr = (String[]) hashSet.toArray(new String[hashSet.size()]);
            Arrays.sort(strArr);
            return strArr;
        }
        throw new IllegalStateException("*resources* not set.");
    }

    public void release() {
        Resource[] resourceArr = this._resources;
        if (resourceArr != null) {
            for (Resource release : resourceArr) {
                release.release();
            }
            return;
        }
        throw new IllegalStateException("*resources* not set.");
    }

    public boolean renameTo(Resource resource) throws SecurityException {
        throw new UnsupportedOperationException();
    }

    public void copyTo(File file) throws IOException {
        int length = this._resources.length;
        while (true) {
            int i = length - 1;
            if (length > 0) {
                this._resources[i].copyTo(file);
                length = i;
            } else {
                return;
            }
        }
    }

    public String toString() {
        Resource[] resourceArr = this._resources;
        if (resourceArr == null) {
            return HttpUrl.PATH_SEGMENT_ENCODE_SET_URI;
        }
        return String.valueOf(Arrays.asList(resourceArr));
    }
}
