/*
 * Decompiled with https://jar.tools
 */
public final class c {
    private int[][] B;
    public static long a;
    public static long b;
    public static int c = 0;
    public static int d = 0;
    public static int e = -1;
    public static int f = -1;
    public static int g = 9999;
    public static int h;
    public static int i;
    public static byte[] j;
    public static int k;
    public static int l;
    public static int m;
    public static int n;
    public static int o;
    public static int p;
    public static short[] q;
    public static short[] r;
    public static byte[] s;
    public static boolean[] t;
    public static boolean[] u;
    static byte[][] v;
    static int[] w;
    static int[] x;
    public static int y = -1;
    public static int z = -1;
    public static int A = 0;

    private boolean b(int var1, int var2, int var3) {
        if ((var1 < 0) || ((var2 < 0) || ((var1 >= this.B.length) || (!(var2 < this.B[0].length))))) {
            return true;
        }
        int var4 = this.B[var1][var2];
        if (this.B[var1][var2] == 0) {
            return false;
        }
        if (!(var4 <= 0) && (!(var4 >= 16384))) {
            return true;
        }
        int var5 = var4 - 16384;
        switch (var3) {
            case 0:
                return true;
            case 4:
                return false;
            case 1:
            case 2:
                if (e.aV[var5][4] == e.aq) {
                    return false;
                }
                return true;
            case 3:
                if (e.aV[var5][4] != e.aq) {
                    return false;
                }
                return true;
            default:
                return false;
        }
    }

    public static void a(int var0, int var1) {
        k = var0;
        l = var1;
    }

    private boolean a(int var1, int var2, int var3, int var4, int var5, int var6, int var7) {
        if (var1 < 0) {
            return false;
        }
        if (var2 < 0) {
            return false;
        }
        if (var1 > k) {
            return false;
        }
        if (var2 > l) {
            return false;
        }
        if (this.b(var1, var2, var7)) {
            return false;
        }
        if (!(var4 != 0) && (!(!this.b(var1 + 1, var2, var7)) && (!(!this.b(var1, var2 + 1, var7))))) {
            return false;
        }
        if (!(var4 != 2) && (!(!this.b(var1 - 1, var2, var7)) && (!(!this.b(var1, var2 + 1, var7))))) {
            return false;
        }
        if (!(var4 != 5) && (!(!this.b(var1 + 1, var2, var7)) && (!(!this.b(var1, var2 - 1, var7))))) {
            return false;
        }
        if (!(var4 != 7) && (!(!this.b(var1 - 1, var2, var7)) && (!(!this.b(var1, var2 - 1, var7))))) {
            return false;
        }
        int var8 = var1 + var2 * k;
        if (!(var1 != var5) && (!(var2 != var6))) {
            s[var8] = (byte)var4;
            return true;
        }
        if (Math.abs(var5 - var1) + Math.abs(var6 - var2) < g) {
            e = var1;
            f = var2;
            g = Math.abs(var5 - var1) + Math.abs(var6 - var2);
        }
        if (u[var8]) {
            return false;
        }
        c = var1 - o;
        d = var2 - p;
        if (d < 0) {
            d = d * -1;
        }
        if (c < 0) {
            c = c * -1;
        }
        if (!(t[var8])) {
            t[var8] = true;
        }
        s[var8] = (byte)var4;
        q[var8] = (short)var3;
        r[var8] = (short)(var3 + c + d);
        return false;
    }

    private int a(int var1, int var2, int var3, int var4, int var5) {
        class __ipndThrow0 {
            <E extends java.lang.Throwable> java.lang.RuntimeException raise(java.lang.Throwable error) throws E {
                throw (E)error;
            }
        }
        java.lang.Object[] __ipndFrame0 = new java.lang.Object[20];
        java.lang.Object[] __ipndStack0 = new java.lang.Object[8];
        __ipndFrame0[1] = var1;
        __ipndFrame0[2] = var2;
        __ipndFrame0[3] = var3;
        __ipndFrame0[4] = var4;
        __ipndFrame0[5] = var5;
        int __ipndState0 = 0;
        try {
        while (true) {
            switch (__ipndState0) {
                case 0: {
                    int __ipndValue0_0_0 = c.k;
                    int __ipndValue0_3_1 = c.l;
                    __ipndFrame0[6] = __ipndValue0_0_0 * __ipndValue0_3_1;
                    int __ipndValue0_9_0 = ((int)(((java.lang.Integer)(__ipndFrame0[1])).intValue()));
                    __ipndState0 = (__ipndValue0_9_0 < 0) ? 17 : 13;
                    continue;
                }
                case 13: {
                    int __ipndValue0_13_0 = ((int)(((java.lang.Integer)(__ipndFrame0[2])).intValue()));
                    __ipndState0 = (__ipndValue0_13_0 >= 0) ? 19 : 17;
                    continue;
                }
                case 17: {
                    return 0;
                }
                case 19: {
                    int __ipndValue0_19_0 = c.h;
                    switch (__ipndValue0_19_0) {
                    case 0: __ipndState0 = 48; break;
                    case 1: __ipndState0 = 217; break;
                    default: __ipndState0 = 1329; break;
                    }
                    continue;
                }
                case 48: {
                    c.e = -1;
                    c.f = -1;
                    c.g = 9999;
                    int __ipndValue0_62_0 = ((int)(((java.lang.Integer)(__ipndFrame0[1])).intValue()));
                    c.m = __ipndValue0_62_0;
                    int __ipndValue0_66_0 = ((int)(((java.lang.Integer)(__ipndFrame0[2])).intValue()));
                    c.n = __ipndValue0_66_0;
                    int __ipndValue0_70_0 = ((int)(((java.lang.Integer)(__ipndFrame0[1])).intValue()));
                    c.y = __ipndValue0_70_0;
                    int __ipndValue0_74_0 = ((int)(((java.lang.Integer)(__ipndFrame0[2])).intValue()));
                    c.z = __ipndValue0_74_0;
                    c.A = 0;
                    int __ipndValue0_82_0 = ((int)(((java.lang.Integer)(__ipndFrame0[3])).intValue()));
                    c.o = __ipndValue0_82_0;
                    int __ipndValue0_86_0 = ((int)(((java.lang.Integer)(__ipndFrame0[4])).intValue()));
                    c.p = __ipndValue0_86_0;
                    int __ipndValue0_91_0 = ((int)(((java.lang.Integer)(__ipndFrame0[6])).intValue()));
                    short[] __ipndValue0_93_0 = new short[__ipndValue0_91_0];
                    c.q = __ipndValue0_93_0;
                    int __ipndValue0_98_0 = ((int)(((java.lang.Integer)(__ipndFrame0[6])).intValue()));
                    short[] __ipndValue0_100_0 = new short[__ipndValue0_98_0];
                    c.r = __ipndValue0_100_0;
                    int __ipndValue0_105_0 = ((int)(((java.lang.Integer)(__ipndFrame0[6])).intValue()));
                    byte[] __ipndValue0_107_0 = new byte[__ipndValue0_105_0];
                    c.s = __ipndValue0_107_0;
                    int __ipndValue0_112_0 = ((int)(((java.lang.Integer)(__ipndFrame0[6])).intValue()));
                    boolean[] __ipndValue0_114_0 = new boolean[__ipndValue0_112_0];
                    c.t = __ipndValue0_114_0;
                    int __ipndValue0_119_0 = ((int)(((java.lang.Integer)(__ipndFrame0[6])).intValue()));
                    boolean[] __ipndValue0_121_0 = new boolean[__ipndValue0_119_0];
                    c.u = __ipndValue0_121_0;
                    __ipndFrame0[7] = 0;
                    __ipndState0 = 129;
                    continue;
                }
                case 129: {
                    int __ipndValue0_129_0 = ((int)(((java.lang.Integer)(__ipndFrame0[7])).intValue()));
                    int __ipndValue0_131_1 = c.l;
                    __ipndState0 = (__ipndValue0_129_0 >= __ipndValue0_131_1) ? 180 : 137;
                    continue;
                }
                case 137: {
                    __ipndFrame0[9] = 0;
                    __ipndState0 = 140;
                    continue;
                }
                case 140: {
                    int __ipndValue0_140_0 = ((int)(((java.lang.Integer)(__ipndFrame0[9])).intValue()));
                    int __ipndValue0_142_1 = c.k;
                    __ipndState0 = (__ipndValue0_140_0 >= __ipndValue0_142_1) ? 174 : 148;
                    continue;
                }
                case 148: {
                    int __ipndValue0_148_0 = ((int)(((java.lang.Integer)(__ipndFrame0[9])).intValue()));
                    int __ipndValue0_150_1 = ((int)(((java.lang.Integer)(__ipndFrame0[7])).intValue()));
                    int __ipndValue0_152_2 = c.k;
                    int __ipndValue0_155_1 = __ipndValue0_150_1 * __ipndValue0_152_2;
                    __ipndFrame0[11] = __ipndValue0_148_0 + __ipndValue0_155_1;
                    short[] __ipndValue0_159_0 = c.r;
                    int __ipndValue0_162_1 = ((int)(((java.lang.Integer)(__ipndFrame0[11])).intValue()));
                    (__ipndValue0_159_0)[__ipndValue0_162_1] = ((short)(((int)(4096))));
                    __ipndFrame0[9] = ((java.lang.Integer)__ipndFrame0[9]).intValue() + (1);
                    __ipndState0 = 140;
                    continue;
                }
                case 174: {
                    __ipndFrame0[7] = ((java.lang.Integer)__ipndFrame0[7]).intValue() + (1);
                    __ipndState0 = 129;
                    continue;
                }
                case 180: {
                    int __ipndValue0_180_0 = ((int)(((java.lang.Integer)(__ipndFrame0[1])).intValue()));
                    int __ipndValue0_181_1 = ((int)(((java.lang.Integer)(__ipndFrame0[2])).intValue()));
                    int __ipndValue0_182_2 = c.k;
                    int __ipndValue0_185_1 = __ipndValue0_181_1 * __ipndValue0_182_2;
                    int __ipndValue0_186_0 = __ipndValue0_180_0 + __ipndValue0_185_1;
                    c.i = __ipndValue0_186_0;
                    boolean[] __ipndValue0_190_0 = c.t;
                    int __ipndValue0_193_1 = c.i;
                    if (__ipndValue0_190_0 instanceof boolean[]) { ((boolean[])(__ipndValue0_190_0))[__ipndValue0_193_1] = ((1 & 1) != 0); } else { ((byte[])(__ipndValue0_190_0))[__ipndValue0_193_1] = (byte)(1); }
                    short[] __ipndValue0_198_0 = c.r;
                    int __ipndValue0_201_1 = c.i;
                    (__ipndValue0_198_0)[__ipndValue0_201_1] = ((short)(((int)(0))));
                    int __ipndValue0_206_0 = c.h;
                    int __ipndValue0_210_0 = __ipndValue0_206_0 + 1;
                    c.h = __ipndValue0_210_0;
                    __ipndState0 = 1329;
                    continue;
                }
                case 217: {
                    int __ipndValue0_217_0 = c.o;
                    int __ipndValue0_220_1 = ((int)(((java.lang.Integer)(__ipndFrame0[3])).intValue()));
                    __ipndState0 = (__ipndValue0_217_0 != __ipndValue0_220_1) ? 246 : 224;
                    continue;
                }
                case 224: {
                    int __ipndValue0_224_0 = c.p;
                    int __ipndValue0_227_1 = ((int)(((java.lang.Integer)(__ipndFrame0[4])).intValue()));
                    __ipndState0 = (__ipndValue0_224_0 != __ipndValue0_227_1) ? 246 : 232;
                    continue;
                }
                case 232: {
                    int __ipndValue0_232_0 = c.m;
                    int __ipndValue0_235_1 = ((int)(((java.lang.Integer)(__ipndFrame0[1])).intValue()));
                    __ipndState0 = (__ipndValue0_232_0 != __ipndValue0_235_1) ? 246 : 239;
                    continue;
                }
                case 239: {
                    int __ipndValue0_239_0 = c.n;
                    int __ipndValue0_242_1 = ((int)(((java.lang.Integer)(__ipndFrame0[2])).intValue()));
                    __ipndState0 = (__ipndValue0_239_0 == __ipndValue0_242_1) ? 257 : 246;
                    continue;
                }
                case 246: {
                    c.j = ((byte[])(null));
                    c.h = 0;
                    return -2;
                }
                case 257: {
                    long __ipndValue0_257_0 = java.lang.System.currentTimeMillis();
                    c.a = __ipndValue0_257_0;
                    __ipndFrame0[7] = 0;
                    __ipndState0 = 266;
                    continue;
                }
                case 266: {
                    int __ipndValue0_266_0 = ((int)(((java.lang.Integer)(__ipndFrame0[7])).intValue()));
                    __ipndState0 = (__ipndValue0_266_0 >= 100) ? 1329 : 273;
                    continue;
                }
                case 273: {
                    __ipndFrame0[8] = 4096;
                    __ipndFrame0[9] = -1;
                    __ipndFrame0[10] = -1;
                    int __ipndValue0_284_0 = ((int)(((java.lang.Integer)(__ipndFrame0[1])).intValue()));
                    int __ipndValue0_285_1 = ((int)(((java.lang.Integer)(__ipndFrame0[3])).intValue()));
                    int __ipndValue0_286_0 = __ipndValue0_284_0 - __ipndValue0_285_1;
                    __ipndFrame0[11] = __ipndValue0_286_0;
                    __ipndState0 = (__ipndValue0_286_0 >= 0) ? 299 : 293;
                    continue;
                }
                case 293: {
                    int __ipndValue0_293_0 = ((int)(((java.lang.Integer)(__ipndFrame0[11])).intValue()));
                    __ipndFrame0[11] = __ipndValue0_293_0 * -1;
                    __ipndState0 = 299;
                    continue;
                }
                case 299: {
                    int __ipndValue0_299_0 = ((int)(((java.lang.Integer)(__ipndFrame0[2])).intValue()));
                    int __ipndValue0_300_1 = ((int)(((java.lang.Integer)(__ipndFrame0[4])).intValue()));
                    int __ipndValue0_302_0 = __ipndValue0_299_0 - __ipndValue0_300_1;
                    __ipndFrame0[12] = __ipndValue0_302_0;
                    __ipndState0 = (__ipndValue0_302_0 >= 0) ? 315 : 309;
                    continue;
                }
                case 309: {
                    int __ipndValue0_309_0 = ((int)(((java.lang.Integer)(__ipndFrame0[12])).intValue()));
                    __ipndFrame0[12] = __ipndValue0_309_0 * -1;
                    __ipndState0 = 315;
                    continue;
                }
                case 315: {
                    int __ipndValue0_315_0 = ((int)(((java.lang.Integer)(__ipndFrame0[7])).intValue()));
                    int __ipndValue0_317_1 = ((int)(((java.lang.Integer)(__ipndFrame0[11])).intValue()));
                    int __ipndValue0_319_2 = ((int)(((java.lang.Integer)(__ipndFrame0[12])).intValue()));
                    int __ipndValue0_321_1 = __ipndValue0_317_1 + __ipndValue0_319_2;
                    int __ipndValue0_324_1 = __ipndValue0_321_1 << 6;
                    __ipndState0 = (__ipndValue0_315_0 <= __ipndValue0_324_1) ? 330 : 328;
                    continue;
                }
                case 328: {
                    return 0;
                }
                case 330: {
                    int __ipndValue0_330_0 = c.z;
                    __ipndFrame0[13] = __ipndValue0_330_0 - 3;
                    __ipndState0 = 337;
                    continue;
                }
                case 337: {
                    int __ipndValue0_337_0 = ((int)(((java.lang.Integer)(__ipndFrame0[13])).intValue()));
                    int __ipndValue0_339_1 = c.z;
                    int __ipndValue0_343_1 = __ipndValue0_339_1 + 3;
                    __ipndState0 = (__ipndValue0_337_0 >= __ipndValue0_343_1) ? 453 : 347;
                    continue;
                }
                case 347: {
                    int __ipndValue0_347_0 = c.y;
                    __ipndFrame0[14] = __ipndValue0_347_0 - 3;
                    __ipndState0 = 354;
                    continue;
                }
                case 354: {
                    int __ipndValue0_354_0 = ((int)(((java.lang.Integer)(__ipndFrame0[14])).intValue()));
                    int __ipndValue0_356_1 = c.y;
                    int __ipndValue0_360_1 = __ipndValue0_356_1 + 3;
                    __ipndState0 = (__ipndValue0_354_0 >= __ipndValue0_360_1) ? 447 : 364;
                    continue;
                }
                case 364: {
                    int __ipndValue0_364_0 = ((int)(((java.lang.Integer)(__ipndFrame0[14])).intValue()));
                    __ipndState0 = (__ipndValue0_364_0 < 0) ? 441 : 369;
                    continue;
                }
                case 369: {
                    int __ipndValue0_369_0 = ((int)(((java.lang.Integer)(__ipndFrame0[14])).intValue()));
                    int __ipndValue0_371_1 = c.k;
                    __ipndState0 = (__ipndValue0_369_0 >= __ipndValue0_371_1) ? 441 : 377;
                    continue;
                }
                case 377: {
                    int __ipndValue0_377_0 = ((int)(((java.lang.Integer)(__ipndFrame0[13])).intValue()));
                    __ipndState0 = (__ipndValue0_377_0 < 0) ? 441 : 382;
                    continue;
                }
                case 382: {
                    int __ipndValue0_382_0 = ((int)(((java.lang.Integer)(__ipndFrame0[13])).intValue()));
                    int __ipndValue0_384_1 = c.l;
                    __ipndState0 = (__ipndValue0_382_0 >= __ipndValue0_384_1) ? 441 : 390;
                    continue;
                }
                case 390: {
                    int __ipndValue0_390_0 = ((int)(((java.lang.Integer)(__ipndFrame0[14])).intValue()));
                    int __ipndValue0_392_1 = ((int)(((java.lang.Integer)(__ipndFrame0[13])).intValue()));
                    int __ipndValue0_394_2 = c.k;
                    int __ipndValue0_397_1 = __ipndValue0_392_1 * __ipndValue0_394_2;
                    int __ipndValue0_398_0 = __ipndValue0_390_0 + __ipndValue0_397_1;
                    c.i = __ipndValue0_398_0;
                    boolean[] __ipndValue0_402_0 = c.t;
                    int __ipndValue0_405_1 = c.i;
                    int __ipndValue0_408_0 = (__ipndValue0_402_0 instanceof boolean[] ? (((boolean[])(__ipndValue0_402_0))[__ipndValue0_405_1] ? 1 : 0) : ((byte[])(__ipndValue0_402_0))[__ipndValue0_405_1]);
                    __ipndState0 = (__ipndValue0_408_0 == 0) ? 441 : 412;
                    continue;
                }
                case 412: {
                    short[] __ipndValue0_412_0 = c.r;
                    int __ipndValue0_415_1 = c.i;
                    int __ipndValue0_418_0 = (__ipndValue0_412_0)[__ipndValue0_415_1];
                    int __ipndValue0_419_1 = ((int)(((java.lang.Integer)(__ipndFrame0[8])).intValue()));
                    __ipndState0 = (__ipndValue0_418_0 >= __ipndValue0_419_1) ? 441 : 424;
                    continue;
                }
                case 424: {
                    short[] __ipndValue0_424_0 = c.r;
                    int __ipndValue0_427_1 = c.i;
                    __ipndFrame0[8] = (__ipndValue0_424_0)[__ipndValue0_427_1];
                    __ipndFrame0[9] = ((int)(((java.lang.Integer)(__ipndFrame0[14])).intValue()));
                    __ipndFrame0[10] = ((int)(((java.lang.Integer)(__ipndFrame0[13])).intValue()));
                    __ipndState0 = 441;
                    continue;
                }
                case 441: {
                    __ipndFrame0[14] = ((java.lang.Integer)__ipndFrame0[14]).intValue() + (1);
                    __ipndState0 = 354;
                    continue;
                }
                case 447: {
                    __ipndFrame0[13] = ((java.lang.Integer)__ipndFrame0[13]).intValue() + (1);
                    __ipndState0 = 337;
                    continue;
                }
                case 453: {
                    int __ipndValue0_453_0 = ((int)(((java.lang.Integer)(__ipndFrame0[9])).intValue()));
                    __ipndState0 = (__ipndValue0_453_0 != -1) ? 591 : 459;
                    continue;
                }
                case 459: {
                    int __ipndValue0_459_0 = c.A;
                    __ipndState0 = (__ipndValue0_459_0 < 100) ? 477 : 467;
                    continue;
                }
                case 467: {
                    c.j = ((byte[])(null));
                    c.h = 0;
                    return 0;
                }
                case 477: {
                    __ipndFrame0[8] = 4096;
                    __ipndFrame0[13] = 0;
                    __ipndState0 = 485;
                    continue;
                }
                case 485: {
                    int __ipndValue0_485_0 = ((int)(((java.lang.Integer)(__ipndFrame0[13])).intValue()));
                    int __ipndValue0_487_1 = c.l;
                    __ipndState0 = (__ipndValue0_485_0 >= __ipndValue0_487_1) ? 567 : 493;
                    continue;
                }
                case 493: {
                    __ipndFrame0[14] = 0;
                    __ipndState0 = 496;
                    continue;
                }
                case 496: {
                    int __ipndValue0_496_0 = ((int)(((java.lang.Integer)(__ipndFrame0[14])).intValue()));
                    int __ipndValue0_498_1 = c.k;
                    __ipndState0 = (__ipndValue0_496_0 >= __ipndValue0_498_1) ? 561 : 504;
                    continue;
                }
                case 504: {
                    int __ipndValue0_504_0 = ((int)(((java.lang.Integer)(__ipndFrame0[14])).intValue()));
                    int __ipndValue0_506_1 = ((int)(((java.lang.Integer)(__ipndFrame0[13])).intValue()));
                    int __ipndValue0_508_2 = c.k;
                    int __ipndValue0_511_1 = __ipndValue0_506_1 * __ipndValue0_508_2;
                    int __ipndValue0_512_0 = __ipndValue0_504_0 + __ipndValue0_511_1;
                    c.i = __ipndValue0_512_0;
                    boolean[] __ipndValue0_516_0 = c.t;
                    int __ipndValue0_519_1 = c.i;
                    int __ipndValue0_522_0 = (__ipndValue0_516_0 instanceof boolean[] ? (((boolean[])(__ipndValue0_516_0))[__ipndValue0_519_1] ? 1 : 0) : ((byte[])(__ipndValue0_516_0))[__ipndValue0_519_1]);
                    __ipndState0 = (__ipndValue0_522_0 == 0) ? 555 : 526;
                    continue;
                }
                case 526: {
                    short[] __ipndValue0_526_0 = c.r;
                    int __ipndValue0_529_1 = c.i;
                    int __ipndValue0_532_0 = (__ipndValue0_526_0)[__ipndValue0_529_1];
                    int __ipndValue0_533_1 = ((int)(((java.lang.Integer)(__ipndFrame0[8])).intValue()));
                    __ipndState0 = (__ipndValue0_532_0 >= __ipndValue0_533_1) ? 555 : 538;
                    continue;
                }
                case 538: {
                    short[] __ipndValue0_538_0 = c.r;
                    int __ipndValue0_541_1 = c.i;
                    __ipndFrame0[8] = (__ipndValue0_538_0)[__ipndValue0_541_1];
                    __ipndFrame0[9] = ((int)(((java.lang.Integer)(__ipndFrame0[14])).intValue()));
                    __ipndFrame0[10] = ((int)(((java.lang.Integer)(__ipndFrame0[13])).intValue()));
                    __ipndState0 = 555;
                    continue;
                }
                case 555: {
                    __ipndFrame0[14] = ((java.lang.Integer)__ipndFrame0[14]).intValue() + (1);
                    __ipndState0 = 496;
                    continue;
                }
                case 561: {
                    __ipndFrame0[13] = ((java.lang.Integer)__ipndFrame0[13]).intValue() + (1);
                    __ipndState0 = 485;
                    continue;
                }
                case 567: {
                    int __ipndValue0_567_0 = ((int)(((java.lang.Integer)(__ipndFrame0[9])).intValue()));
                    __ipndState0 = (__ipndValue0_567_0 != -1) ? 583 : 573;
                    continue;
                }
                case 573: {
                    c.j = ((byte[])(null));
                    c.h = 0;
                    return 0;
                }
                case 583: {
                    int __ipndValue0_583_0 = c.A;
                    int __ipndValue0_587_0 = __ipndValue0_583_0 + 1;
                    __ipndStack0[0] = __ipndValue0_587_0;
                    __ipndState0 = 598;
                    continue;
                }
                case 591: {
                    int __ipndValue0_591_0 = c.A;
                    __ipndState0 = (__ipndValue0_591_0 <= 0) ? 601 : 597;
                    continue;
                }
                case 597: {
                    __ipndStack0[0] = 0;
                    __ipndState0 = 598;
                    continue;
                }
                case 598: {
                    java.lang.Object __ipndIncoming0_0 = __ipndStack0[0];
                    __ipndStack0[0] = null;
                    c.A = ((int)(((java.lang.Integer)(__ipndIncoming0_0)).intValue()));
                    __ipndState0 = 601;
                    continue;
                }
                case 601: {
                    int __ipndValue0_601_0 = ((int)(((java.lang.Integer)(__ipndFrame0[9])).intValue()));
                    c.y = __ipndValue0_601_0;
                    int __ipndValue0_606_0 = ((int)(((java.lang.Integer)(__ipndFrame0[10])).intValue()));
                    c.z = __ipndValue0_606_0;
                    int __ipndValue0_611_0 = ((int)(((java.lang.Integer)(__ipndFrame0[9])).intValue()));
                    int __ipndValue0_613_1 = ((int)(((java.lang.Integer)(__ipndFrame0[10])).intValue()));
                    int __ipndValue0_615_2 = c.k;
                    int __ipndValue0_618_1 = __ipndValue0_613_1 * __ipndValue0_615_2;
                    int __ipndValue0_619_0 = __ipndValue0_611_0 + __ipndValue0_618_1;
                    c.i = __ipndValue0_619_0;
                    boolean[] __ipndValue0_623_0 = c.t;
                    int __ipndValue0_626_1 = c.i;
                    if (__ipndValue0_623_0 instanceof boolean[]) { ((boolean[])(__ipndValue0_623_0))[__ipndValue0_626_1] = ((0 & 1) != 0); } else { ((byte[])(__ipndValue0_623_0))[__ipndValue0_626_1] = (byte)(0); }
                    boolean[] __ipndValue0_631_0 = c.u;
                    int __ipndValue0_634_1 = c.i;
                    if (__ipndValue0_631_0 instanceof boolean[]) { ((boolean[])(__ipndValue0_631_0))[__ipndValue0_634_1] = ((1 & 1) != 0); } else { ((byte[])(__ipndValue0_631_0))[__ipndValue0_634_1] = (byte)(1); }
                    __ipndFrame0[8] = ((java.lang.Integer)__ipndFrame0[8]).intValue() + (2);
                    int __ipndValue0_643_1 = ((int)(((java.lang.Integer)(__ipndFrame0[9])).intValue()));
                    int __ipndValue0_646_1 = __ipndValue0_643_1 - 1;
                    int __ipndValue0_647_2 = ((int)(((java.lang.Integer)(__ipndFrame0[10])).intValue()));
                    int __ipndValue0_650_2 = __ipndValue0_647_2 - 1;
                    int __ipndValue0_651_3 = ((int)(((java.lang.Integer)(__ipndFrame0[8])).intValue()));
                    int __ipndValue0_654_3 = __ipndValue0_651_3 + 1;
                    int __ipndValue0_656_5 = ((int)(((java.lang.Integer)(__ipndFrame0[3])).intValue()));
                    int __ipndValue0_657_6 = ((int)(((java.lang.Integer)(__ipndFrame0[4])).intValue()));
                    int __ipndValue0_659_7 = ((int)(((java.lang.Integer)(__ipndFrame0[5])).intValue()));
                    int __ipndValue0_661_0 = ((int)(((this.a(__ipndValue0_646_1, __ipndValue0_650_2, __ipndValue0_654_3, 0, __ipndValue0_656_5, __ipndValue0_657_6, __ipndValue0_659_7)) ? 1 : 0)));
                    __ipndFrame0[13] = __ipndValue0_661_0;
                    __ipndState0 = (__ipndValue0_661_0 != 0) ? 690 : 670;
                    continue;
                }
                case 670: {
                    int __ipndValue0_671_1 = ((int)(((java.lang.Integer)(__ipndFrame0[9])).intValue()));
                    int __ipndValue0_673_2 = ((int)(((java.lang.Integer)(__ipndFrame0[10])).intValue()));
                    int __ipndValue0_676_2 = __ipndValue0_673_2 - 1;
                    int __ipndValue0_677_3 = ((int)(((java.lang.Integer)(__ipndFrame0[8])).intValue()));
                    int __ipndValue0_680_5 = ((int)(((java.lang.Integer)(__ipndFrame0[3])).intValue()));
                    int __ipndValue0_681_6 = ((int)(((java.lang.Integer)(__ipndFrame0[4])).intValue()));
                    int __ipndValue0_683_7 = ((int)(((java.lang.Integer)(__ipndFrame0[5])).intValue()));
                    __ipndFrame0[13] = ((int)(((this.a(__ipndValue0_671_1, __ipndValue0_676_2, __ipndValue0_677_3, 1, __ipndValue0_680_5, __ipndValue0_681_6, __ipndValue0_683_7)) ? 1 : 0)));
                    __ipndState0 = 690;
                    continue;
                }
                case 690: {
                    int __ipndValue0_690_0 = ((int)(((java.lang.Integer)(__ipndFrame0[13])).intValue()));
                    __ipndState0 = (__ipndValue0_690_0 != 0) ? 719 : 695;
                    continue;
                }
                case 695: {
                    int __ipndValue0_696_1 = ((int)(((java.lang.Integer)(__ipndFrame0[9])).intValue()));
                    int __ipndValue0_699_1 = __ipndValue0_696_1 + 1;
                    int __ipndValue0_700_2 = ((int)(((java.lang.Integer)(__ipndFrame0[10])).intValue()));
                    int __ipndValue0_703_2 = __ipndValue0_700_2 - 1;
                    int __ipndValue0_704_3 = ((int)(((java.lang.Integer)(__ipndFrame0[8])).intValue()));
                    int __ipndValue0_707_3 = __ipndValue0_704_3 + 1;
                    int __ipndValue0_709_5 = ((int)(((java.lang.Integer)(__ipndFrame0[3])).intValue()));
                    int __ipndValue0_710_6 = ((int)(((java.lang.Integer)(__ipndFrame0[4])).intValue()));
                    int __ipndValue0_712_7 = ((int)(((java.lang.Integer)(__ipndFrame0[5])).intValue()));
                    __ipndFrame0[13] = ((int)(((this.a(__ipndValue0_699_1, __ipndValue0_703_2, __ipndValue0_707_3, 2, __ipndValue0_709_5, __ipndValue0_710_6, __ipndValue0_712_7)) ? 1 : 0)));
                    __ipndState0 = 719;
                    continue;
                }
                case 719: {
                    int __ipndValue0_719_0 = ((int)(((java.lang.Integer)(__ipndFrame0[13])).intValue()));
                    __ipndState0 = (__ipndValue0_719_0 != 0) ? 744 : 724;
                    continue;
                }
                case 724: {
                    int __ipndValue0_725_1 = ((int)(((java.lang.Integer)(__ipndFrame0[9])).intValue()));
                    int __ipndValue0_728_1 = __ipndValue0_725_1 - 1;
                    int __ipndValue0_729_2 = ((int)(((java.lang.Integer)(__ipndFrame0[10])).intValue()));
                    int __ipndValue0_731_3 = ((int)(((java.lang.Integer)(__ipndFrame0[8])).intValue()));
                    int __ipndValue0_734_5 = ((int)(((java.lang.Integer)(__ipndFrame0[3])).intValue()));
                    int __ipndValue0_735_6 = ((int)(((java.lang.Integer)(__ipndFrame0[4])).intValue()));
                    int __ipndValue0_737_7 = ((int)(((java.lang.Integer)(__ipndFrame0[5])).intValue()));
                    __ipndFrame0[13] = ((int)(((this.a(__ipndValue0_728_1, __ipndValue0_729_2, __ipndValue0_731_3, 3, __ipndValue0_734_5, __ipndValue0_735_6, __ipndValue0_737_7)) ? 1 : 0)));
                    __ipndState0 = 744;
                    continue;
                }
                case 744: {
                    int __ipndValue0_744_0 = ((int)(((java.lang.Integer)(__ipndFrame0[13])).intValue()));
                    __ipndState0 = (__ipndValue0_744_0 != 0) ? 769 : 749;
                    continue;
                }
                case 749: {
                    int __ipndValue0_750_1 = ((int)(((java.lang.Integer)(__ipndFrame0[9])).intValue()));
                    int __ipndValue0_753_1 = __ipndValue0_750_1 + 1;
                    int __ipndValue0_754_2 = ((int)(((java.lang.Integer)(__ipndFrame0[10])).intValue()));
                    int __ipndValue0_756_3 = ((int)(((java.lang.Integer)(__ipndFrame0[8])).intValue()));
                    int __ipndValue0_759_5 = ((int)(((java.lang.Integer)(__ipndFrame0[3])).intValue()));
                    int __ipndValue0_760_6 = ((int)(((java.lang.Integer)(__ipndFrame0[4])).intValue()));
                    int __ipndValue0_762_7 = ((int)(((java.lang.Integer)(__ipndFrame0[5])).intValue()));
                    __ipndFrame0[13] = ((int)(((this.a(__ipndValue0_753_1, __ipndValue0_754_2, __ipndValue0_756_3, 4, __ipndValue0_759_5, __ipndValue0_760_6, __ipndValue0_762_7)) ? 1 : 0)));
                    __ipndState0 = 769;
                    continue;
                }
                case 769: {
                    int __ipndValue0_769_0 = ((int)(((java.lang.Integer)(__ipndFrame0[13])).intValue()));
                    __ipndState0 = (__ipndValue0_769_0 != 0) ? 798 : 774;
                    continue;
                }
                case 774: {
                    int __ipndValue0_775_1 = ((int)(((java.lang.Integer)(__ipndFrame0[9])).intValue()));
                    int __ipndValue0_778_1 = __ipndValue0_775_1 - 1;
                    int __ipndValue0_779_2 = ((int)(((java.lang.Integer)(__ipndFrame0[10])).intValue()));
                    int __ipndValue0_782_2 = __ipndValue0_779_2 + 1;
                    int __ipndValue0_783_3 = ((int)(((java.lang.Integer)(__ipndFrame0[8])).intValue()));
                    int __ipndValue0_786_3 = __ipndValue0_783_3 + 1;
                    int __ipndValue0_788_5 = ((int)(((java.lang.Integer)(__ipndFrame0[3])).intValue()));
                    int __ipndValue0_789_6 = ((int)(((java.lang.Integer)(__ipndFrame0[4])).intValue()));
                    int __ipndValue0_791_7 = ((int)(((java.lang.Integer)(__ipndFrame0[5])).intValue()));
                    __ipndFrame0[13] = ((int)(((this.a(__ipndValue0_778_1, __ipndValue0_782_2, __ipndValue0_786_3, 5, __ipndValue0_788_5, __ipndValue0_789_6, __ipndValue0_791_7)) ? 1 : 0)));
                    __ipndState0 = 798;
                    continue;
                }
                case 798: {
                    int __ipndValue0_798_0 = ((int)(((java.lang.Integer)(__ipndFrame0[13])).intValue()));
                    __ipndState0 = (__ipndValue0_798_0 != 0) ? 824 : 803;
                    continue;
                }
                case 803: {
                    int __ipndValue0_804_1 = ((int)(((java.lang.Integer)(__ipndFrame0[9])).intValue()));
                    int __ipndValue0_806_2 = ((int)(((java.lang.Integer)(__ipndFrame0[10])).intValue()));
                    int __ipndValue0_809_2 = __ipndValue0_806_2 + 1;
                    int __ipndValue0_810_3 = ((int)(((java.lang.Integer)(__ipndFrame0[8])).intValue()));
                    int __ipndValue0_814_5 = ((int)(((java.lang.Integer)(__ipndFrame0[3])).intValue()));
                    int __ipndValue0_815_6 = ((int)(((java.lang.Integer)(__ipndFrame0[4])).intValue()));
                    int __ipndValue0_817_7 = ((int)(((java.lang.Integer)(__ipndFrame0[5])).intValue()));
                    __ipndFrame0[13] = ((int)(((this.a(__ipndValue0_804_1, __ipndValue0_809_2, __ipndValue0_810_3, 6, __ipndValue0_814_5, __ipndValue0_815_6, __ipndValue0_817_7)) ? 1 : 0)));
                    __ipndState0 = 824;
                    continue;
                }
                case 824: {
                    int __ipndValue0_824_0 = ((int)(((java.lang.Integer)(__ipndFrame0[13])).intValue()));
                    __ipndState0 = (__ipndValue0_824_0 != 0) ? 854 : 829;
                    continue;
                }
                case 829: {
                    int __ipndValue0_830_1 = ((int)(((java.lang.Integer)(__ipndFrame0[9])).intValue()));
                    int __ipndValue0_833_1 = __ipndValue0_830_1 + 1;
                    int __ipndValue0_834_2 = ((int)(((java.lang.Integer)(__ipndFrame0[10])).intValue()));
                    int __ipndValue0_837_2 = __ipndValue0_834_2 + 1;
                    int __ipndValue0_838_3 = ((int)(((java.lang.Integer)(__ipndFrame0[8])).intValue()));
                    int __ipndValue0_841_3 = __ipndValue0_838_3 + 1;
                    int __ipndValue0_844_5 = ((int)(((java.lang.Integer)(__ipndFrame0[3])).intValue()));
                    int __ipndValue0_845_6 = ((int)(((java.lang.Integer)(__ipndFrame0[4])).intValue()));
                    int __ipndValue0_847_7 = ((int)(((java.lang.Integer)(__ipndFrame0[5])).intValue()));
                    __ipndFrame0[13] = ((int)(((this.a(__ipndValue0_833_1, __ipndValue0_837_2, __ipndValue0_841_3, 7, __ipndValue0_844_5, __ipndValue0_845_6, __ipndValue0_847_7)) ? 1 : 0)));
                    __ipndState0 = 854;
                    continue;
                }
                case 854: {
                    int __ipndValue0_854_0 = ((int)(((java.lang.Integer)(__ipndFrame0[13])).intValue()));
                    __ipndState0 = (__ipndValue0_854_0 == 0) ? 1323 : 859;
                    continue;
                }
                case 859: {
                    int __ipndValue0_859_0 = c.o;
                    int __ipndValue0_862_1 = ((int)(((java.lang.Integer)(__ipndFrame0[3])).intValue()));
                    __ipndState0 = (__ipndValue0_859_0 != __ipndValue0_862_1) ? 888 : 866;
                    continue;
                }
                case 866: {
                    int __ipndValue0_866_0 = c.p;
                    int __ipndValue0_869_1 = ((int)(((java.lang.Integer)(__ipndFrame0[4])).intValue()));
                    __ipndState0 = (__ipndValue0_866_0 != __ipndValue0_869_1) ? 888 : 874;
                    continue;
                }
                case 874: {
                    int __ipndValue0_874_0 = c.m;
                    int __ipndValue0_877_1 = ((int)(((java.lang.Integer)(__ipndFrame0[1])).intValue()));
                    __ipndState0 = (__ipndValue0_874_0 != __ipndValue0_877_1) ? 888 : 881;
                    continue;
                }
                case 881: {
                    int __ipndValue0_881_0 = c.n;
                    int __ipndValue0_884_1 = ((int)(((java.lang.Integer)(__ipndFrame0[2])).intValue()));
                    __ipndState0 = (__ipndValue0_881_0 == __ipndValue0_884_1) ? 899 : 888;
                    continue;
                }
                case 888: {
                    c.j = ((byte[])(null));
                    c.h = 0;
                    return -2;
                }
                case 899: {
                    __ipndFrame0[14] = 0;
                    __ipndFrame0[15] = ((int)(((java.lang.Integer)(__ipndFrame0[3])).intValue()));
                    __ipndFrame0[16] = ((int)(((java.lang.Integer)(__ipndFrame0[4])).intValue()));
                    __ipndFrame0[17] = 0;
                    __ipndState0 = 912;
                    continue;
                }
                case 912: {
                    int __ipndValue0_912_0 = ((int)(((java.lang.Integer)(__ipndFrame0[17])).intValue()));
                    __ipndState0 = (__ipndValue0_912_0 != 0) ? 1082 : 917;
                    continue;
                }
                case 917: {
                    int __ipndValue0_917_0 = ((int)(((java.lang.Integer)(__ipndFrame0[15])).intValue()));
                    int __ipndValue0_919_1 = c.m;
                    __ipndState0 = (__ipndValue0_917_0 != __ipndValue0_919_1) ? 936 : 925;
                    continue;
                }
                case 925: {
                    int __ipndValue0_925_0 = ((int)(((java.lang.Integer)(__ipndFrame0[16])).intValue()));
                    int __ipndValue0_927_1 = c.n;
                    __ipndState0 = (__ipndValue0_925_0 != __ipndValue0_927_1) ? 936 : 933;
                    continue;
                }
                case 933: {
                    __ipndFrame0[17] = 1;
                    __ipndState0 = 936;
                    continue;
                }
                case 936: {
                    int __ipndValue0_936_0 = ((int)(((java.lang.Integer)(__ipndFrame0[15])).intValue()));
                    int __ipndValue0_938_1 = ((int)(((java.lang.Integer)(__ipndFrame0[16])).intValue()));
                    int __ipndValue0_940_2 = c.k;
                    int __ipndValue0_943_1 = __ipndValue0_938_1 * __ipndValue0_940_2;
                    int __ipndValue0_944_0 = __ipndValue0_936_0 + __ipndValue0_943_1;
                    c.i = __ipndValue0_944_0;
                    byte[] __ipndValue0_948_0 = c.s;
                    int __ipndValue0_951_1 = c.i;
                    int __ipndValue0_954_0 = (__ipndValue0_948_0 instanceof boolean[] ? (((boolean[])(__ipndValue0_948_0))[__ipndValue0_951_1] ? 1 : 0) : ((byte[])(__ipndValue0_948_0))[__ipndValue0_951_1]);
                    __ipndState0 = (__ipndValue0_954_0 != 0) ? 967 : 958;
                    continue;
                }
                case 958: {
                    __ipndFrame0[15] = ((java.lang.Integer)__ipndFrame0[15]).intValue() + (1);
                    __ipndFrame0[16] = ((java.lang.Integer)__ipndFrame0[16]).intValue() + (1);
                    __ipndState0 = 1076;
                    continue;
                }
                case 967: {
                    byte[] __ipndValue0_967_0 = c.s;
                    int __ipndValue0_970_1 = c.i;
                    int __ipndValue0_973_0 = (__ipndValue0_967_0 instanceof boolean[] ? (((boolean[])(__ipndValue0_967_0))[__ipndValue0_970_1] ? 1 : 0) : ((byte[])(__ipndValue0_967_0))[__ipndValue0_970_1]);
                    __ipndState0 = (__ipndValue0_973_0 != 1) ? 984 : 978;
                    continue;
                }
                case 978: {
                    __ipndFrame0[16] = ((java.lang.Integer)__ipndFrame0[16]).intValue() + (1);
                    __ipndState0 = 1076;
                    continue;
                }
                case 984: {
                    byte[] __ipndValue0_984_0 = c.s;
                    int __ipndValue0_987_1 = c.i;
                    int __ipndValue0_990_0 = (__ipndValue0_984_0 instanceof boolean[] ? (((boolean[])(__ipndValue0_984_0))[__ipndValue0_987_1] ? 1 : 0) : ((byte[])(__ipndValue0_984_0))[__ipndValue0_987_1]);
                    __ipndState0 = (__ipndValue0_990_0 != 2) ? 1004 : 995;
                    continue;
                }
                case 995: {
                    __ipndFrame0[15] = ((java.lang.Integer)__ipndFrame0[15]).intValue() + (-1);
                    __ipndFrame0[16] = ((java.lang.Integer)__ipndFrame0[16]).intValue() + (1);
                    __ipndState0 = 1076;
                    continue;
                }
                case 1004: {
                    byte[] __ipndValue0_1004_0 = c.s;
                    int __ipndValue0_1007_1 = c.i;
                    int __ipndValue0_1010_0 = (__ipndValue0_1004_0 instanceof boolean[] ? (((boolean[])(__ipndValue0_1004_0))[__ipndValue0_1007_1] ? 1 : 0) : ((byte[])(__ipndValue0_1004_0))[__ipndValue0_1007_1]);
                    __ipndState0 = (__ipndValue0_1010_0 != 3) ? 1021 : 1015;
                    continue;
                }
                case 1015: {
                    __ipndFrame0[15] = ((java.lang.Integer)__ipndFrame0[15]).intValue() + (1);
                    __ipndState0 = 1076;
                    continue;
                }
                case 1021: {
                    byte[] __ipndValue0_1021_0 = c.s;
                    int __ipndValue0_1024_1 = c.i;
                    int __ipndValue0_1027_0 = (__ipndValue0_1021_0 instanceof boolean[] ? (((boolean[])(__ipndValue0_1021_0))[__ipndValue0_1024_1] ? 1 : 0) : ((byte[])(__ipndValue0_1021_0))[__ipndValue0_1024_1]);
                    __ipndState0 = (__ipndValue0_1027_0 != 4) ? 1038 : 1032;
                    continue;
                }
                case 1032: {
                    __ipndFrame0[15] = ((java.lang.Integer)__ipndFrame0[15]).intValue() + (-1);
                    __ipndState0 = 1076;
                    continue;
                }
                case 1038: {
                    byte[] __ipndValue0_1038_0 = c.s;
                    int __ipndValue0_1041_1 = c.i;
                    int __ipndValue0_1044_0 = (__ipndValue0_1038_0 instanceof boolean[] ? (((boolean[])(__ipndValue0_1038_0))[__ipndValue0_1041_1] ? 1 : 0) : ((byte[])(__ipndValue0_1038_0))[__ipndValue0_1041_1]);
                    __ipndState0 = (__ipndValue0_1044_0 != 5) ? 1055 : 1049;
                    continue;
                }
                case 1049: {
                    __ipndFrame0[15] = ((java.lang.Integer)__ipndFrame0[15]).intValue() + (1);
                    __ipndState0 = 1073;
                    continue;
                }
                case 1055: {
                    byte[] __ipndValue0_1055_0 = c.s;
                    int __ipndValue0_1058_1 = c.i;
                    int __ipndValue0_1061_0 = (__ipndValue0_1055_0 instanceof boolean[] ? (((boolean[])(__ipndValue0_1055_0))[__ipndValue0_1058_1] ? 1 : 0) : ((byte[])(__ipndValue0_1055_0))[__ipndValue0_1058_1]);
                    __ipndState0 = (__ipndValue0_1061_0 != 6) ? 1070 : 1067;
                    continue;
                }
                case 1067: {
                    __ipndState0 = 1073;
                    continue;
                }
                case 1070: {
                    __ipndFrame0[15] = ((java.lang.Integer)__ipndFrame0[15]).intValue() + (-1);
                    __ipndState0 = 1073;
                    continue;
                }
                case 1073: {
                    __ipndFrame0[16] = ((java.lang.Integer)__ipndFrame0[16]).intValue() + (-1);
                    __ipndState0 = 1076;
                    continue;
                }
                case 1076: {
                    __ipndFrame0[14] = ((java.lang.Integer)__ipndFrame0[14]).intValue() + (1);
                    __ipndState0 = 912;
                    continue;
                }
                case 1082: {
                    int __ipndValue0_1082_0 = ((int)(((java.lang.Integer)(__ipndFrame0[14])).intValue()));
                    int __ipndValue0_1085_0 = __ipndValue0_1082_0 * 2;
                    byte[] __ipndValue0_1086_0 = new byte[__ipndValue0_1085_0];
                    c.j = __ipndValue0_1086_0;
                    __ipndFrame0[14] = 0;
                    __ipndFrame0[17] = 0;
                    __ipndFrame0[15] = ((int)(((java.lang.Integer)(__ipndFrame0[3])).intValue()));
                    __ipndFrame0[16] = ((int)(((java.lang.Integer)(__ipndFrame0[4])).intValue()));
                    __ipndState0 = 1104;
                    continue;
                }
                case 1104: {
                    int __ipndValue0_1104_0 = ((int)(((java.lang.Integer)(__ipndFrame0[17])).intValue()));
                    __ipndState0 = (__ipndValue0_1104_0 != 0) ? 1312 : 1109;
                    continue;
                }
                case 1109: {
                    int __ipndValue0_1109_0 = ((int)(((java.lang.Integer)(__ipndFrame0[15])).intValue()));
                    int __ipndValue0_1111_1 = c.m;
                    __ipndState0 = (__ipndValue0_1109_0 != __ipndValue0_1111_1) ? 1128 : 1117;
                    continue;
                }
                case 1117: {
                    int __ipndValue0_1117_0 = ((int)(((java.lang.Integer)(__ipndFrame0[16])).intValue()));
                    int __ipndValue0_1119_1 = c.n;
                    __ipndState0 = (__ipndValue0_1117_0 != __ipndValue0_1119_1) ? 1128 : 1125;
                    continue;
                }
                case 1125: {
                    __ipndFrame0[17] = 1;
                    __ipndState0 = 1128;
                    continue;
                }
                case 1128: {
                    byte[] __ipndValue0_1128_0 = c.j;
                    int __ipndValue0_1131_0 = java.lang.reflect.Array.getLength(__ipndValue0_1128_0);
                    int __ipndValue0_1133_0 = __ipndValue0_1131_0 >> 1;
                    int __ipndValue0_1134_1 = ((int)(((java.lang.Integer)(__ipndFrame0[14])).intValue()));
                    int __ipndValue0_1136_0 = __ipndValue0_1133_0 - __ipndValue0_1134_1;
                    int __ipndValue0_1138_0 = __ipndValue0_1136_0 - 1;
                    __ipndFrame0[18] = __ipndValue0_1138_0;
                    __ipndFrame0[19] = __ipndValue0_1138_0 << 1;
                    byte[] __ipndValue0_1146_0 = c.j;
                    int __ipndValue0_1149_1 = ((int)(((java.lang.Integer)(__ipndFrame0[19])).intValue()));
                    int __ipndValue0_1151_2 = ((int)(((java.lang.Integer)(__ipndFrame0[15])).intValue()));
                    int __ipndValue0_1153_2 = ((int)(((int)((byte)__ipndValue0_1151_2))));
                    if (__ipndValue0_1146_0 instanceof boolean[]) { ((boolean[])(__ipndValue0_1146_0))[__ipndValue0_1149_1] = ((__ipndValue0_1153_2 & 1) != 0); } else { ((byte[])(__ipndValue0_1146_0))[__ipndValue0_1149_1] = (byte)(__ipndValue0_1153_2); }
                    byte[] __ipndValue0_1155_0 = c.j;
                    int __ipndValue0_1158_1 = ((int)(((java.lang.Integer)(__ipndFrame0[19])).intValue()));
                    int __ipndValue0_1161_1 = __ipndValue0_1158_1 + 1;
                    int __ipndValue0_1162_2 = ((int)(((java.lang.Integer)(__ipndFrame0[16])).intValue()));
                    int __ipndValue0_1164_2 = ((int)(((int)((byte)__ipndValue0_1162_2))));
                    if (__ipndValue0_1155_0 instanceof boolean[]) { ((boolean[])(__ipndValue0_1155_0))[__ipndValue0_1161_1] = ((__ipndValue0_1164_2 & 1) != 0); } else { ((byte[])(__ipndValue0_1155_0))[__ipndValue0_1161_1] = (byte)(__ipndValue0_1164_2); }
                    int __ipndValue0_1166_0 = ((int)(((java.lang.Integer)(__ipndFrame0[15])).intValue()));
                    int __ipndValue0_1168_1 = ((int)(((java.lang.Integer)(__ipndFrame0[16])).intValue()));
                    int __ipndValue0_1170_2 = c.k;
                    int __ipndValue0_1173_1 = __ipndValue0_1168_1 * __ipndValue0_1170_2;
                    int __ipndValue0_1174_0 = __ipndValue0_1166_0 + __ipndValue0_1173_1;
                    c.i = __ipndValue0_1174_0;
                    byte[] __ipndValue0_1178_0 = c.s;
                    int __ipndValue0_1181_1 = c.i;
                    int __ipndValue0_1184_0 = (__ipndValue0_1178_0 instanceof boolean[] ? (((boolean[])(__ipndValue0_1178_0))[__ipndValue0_1181_1] ? 1 : 0) : ((byte[])(__ipndValue0_1178_0))[__ipndValue0_1181_1]);
                    __ipndState0 = (__ipndValue0_1184_0 != 0) ? 1197 : 1188;
                    continue;
                }
                case 1188: {
                    __ipndFrame0[15] = ((java.lang.Integer)__ipndFrame0[15]).intValue() + (1);
                    __ipndFrame0[16] = ((java.lang.Integer)__ipndFrame0[16]).intValue() + (1);
                    __ipndState0 = 1306;
                    continue;
                }
                case 1197: {
                    byte[] __ipndValue0_1197_0 = c.s;
                    int __ipndValue0_1200_1 = c.i;
                    int __ipndValue0_1203_0 = (__ipndValue0_1197_0 instanceof boolean[] ? (((boolean[])(__ipndValue0_1197_0))[__ipndValue0_1200_1] ? 1 : 0) : ((byte[])(__ipndValue0_1197_0))[__ipndValue0_1200_1]);
                    __ipndState0 = (__ipndValue0_1203_0 != 1) ? 1214 : 1208;
                    continue;
                }
                case 1208: {
                    __ipndFrame0[16] = ((java.lang.Integer)__ipndFrame0[16]).intValue() + (1);
                    __ipndState0 = 1306;
                    continue;
                }
                case 1214: {
                    byte[] __ipndValue0_1214_0 = c.s;
                    int __ipndValue0_1217_1 = c.i;
                    int __ipndValue0_1220_0 = (__ipndValue0_1214_0 instanceof boolean[] ? (((boolean[])(__ipndValue0_1214_0))[__ipndValue0_1217_1] ? 1 : 0) : ((byte[])(__ipndValue0_1214_0))[__ipndValue0_1217_1]);
                    __ipndState0 = (__ipndValue0_1220_0 != 2) ? 1234 : 1225;
                    continue;
                }
                case 1225: {
                    __ipndFrame0[15] = ((java.lang.Integer)__ipndFrame0[15]).intValue() + (-1);
                    __ipndFrame0[16] = ((java.lang.Integer)__ipndFrame0[16]).intValue() + (1);
                    __ipndState0 = 1306;
                    continue;
                }
                case 1234: {
                    byte[] __ipndValue0_1234_0 = c.s;
                    int __ipndValue0_1237_1 = c.i;
                    int __ipndValue0_1240_0 = (__ipndValue0_1234_0 instanceof boolean[] ? (((boolean[])(__ipndValue0_1234_0))[__ipndValue0_1237_1] ? 1 : 0) : ((byte[])(__ipndValue0_1234_0))[__ipndValue0_1237_1]);
                    __ipndState0 = (__ipndValue0_1240_0 != 3) ? 1251 : 1245;
                    continue;
                }
                case 1245: {
                    __ipndFrame0[15] = ((java.lang.Integer)__ipndFrame0[15]).intValue() + (1);
                    __ipndState0 = 1306;
                    continue;
                }
                case 1251: {
                    byte[] __ipndValue0_1251_0 = c.s;
                    int __ipndValue0_1254_1 = c.i;
                    int __ipndValue0_1257_0 = (__ipndValue0_1251_0 instanceof boolean[] ? (((boolean[])(__ipndValue0_1251_0))[__ipndValue0_1254_1] ? 1 : 0) : ((byte[])(__ipndValue0_1251_0))[__ipndValue0_1254_1]);
                    __ipndState0 = (__ipndValue0_1257_0 != 4) ? 1268 : 1262;
                    continue;
                }
                case 1262: {
                    __ipndFrame0[15] = ((java.lang.Integer)__ipndFrame0[15]).intValue() + (-1);
                    __ipndState0 = 1306;
                    continue;
                }
                case 1268: {
                    byte[] __ipndValue0_1268_0 = c.s;
                    int __ipndValue0_1271_1 = c.i;
                    int __ipndValue0_1274_0 = (__ipndValue0_1268_0 instanceof boolean[] ? (((boolean[])(__ipndValue0_1268_0))[__ipndValue0_1271_1] ? 1 : 0) : ((byte[])(__ipndValue0_1268_0))[__ipndValue0_1271_1]);
                    __ipndState0 = (__ipndValue0_1274_0 != 5) ? 1285 : 1279;
                    continue;
                }
                case 1279: {
                    __ipndFrame0[15] = ((java.lang.Integer)__ipndFrame0[15]).intValue() + (1);
                    __ipndState0 = 1303;
                    continue;
                }
                case 1285: {
                    byte[] __ipndValue0_1285_0 = c.s;
                    int __ipndValue0_1288_1 = c.i;
                    int __ipndValue0_1291_0 = (__ipndValue0_1285_0 instanceof boolean[] ? (((boolean[])(__ipndValue0_1285_0))[__ipndValue0_1288_1] ? 1 : 0) : ((byte[])(__ipndValue0_1285_0))[__ipndValue0_1288_1]);
                    __ipndState0 = (__ipndValue0_1291_0 != 6) ? 1300 : 1297;
                    continue;
                }
                case 1297: {
                    __ipndState0 = 1303;
                    continue;
                }
                case 1300: {
                    __ipndFrame0[15] = ((java.lang.Integer)__ipndFrame0[15]).intValue() + (-1);
                    __ipndState0 = 1303;
                    continue;
                }
                case 1303: {
                    __ipndFrame0[16] = ((java.lang.Integer)__ipndFrame0[16]).intValue() + (-1);
                    __ipndState0 = 1306;
                    continue;
                }
                case 1306: {
                    __ipndFrame0[14] = ((java.lang.Integer)__ipndFrame0[14]).intValue() + (1);
                    __ipndState0 = 1104;
                    continue;
                }
                case 1312: {
                    c.h = 0;
                    byte[] __ipndValue0_1316_0 = c.j;
                    int __ipndValue0_1319_0 = java.lang.reflect.Array.getLength(__ipndValue0_1316_0);
                    return __ipndValue0_1319_0 >> 1;
                }
                case 1323: {
                    __ipndFrame0[7] = ((java.lang.Integer)__ipndFrame0[7]).intValue() + (1);
                    __ipndState0 = 266;
                    continue;
                }
                case 1329: {
                    return -1;
                }
                default: throw new java.lang.IllegalStateException();
            }
        }
        } catch (java.lang.Throwable __ipndError0) {
            throw new __ipndThrow0().<java.lang.RuntimeException>raise(__ipndError0);
        }
    }

    public final void a(int[][] var1, int var2, int var3, int var4) {
        this.B = var1;
        v = new byte[var2][];
        w = new int[var2];
        x = new int[var2 << 1];
        c.a(var3, var4);
    }

    public static void a(int var0) {
        v[var0] = null;
        w[var0] = 0;
        int var1 = var0 << 1;
        x[var1] = -1;
        x[var1 + 1] = -1;
    }

    private static byte c(int var0, int var1) {
        class __ipndThrow0 {
            <E extends java.lang.Throwable> java.lang.RuntimeException raise(java.lang.Throwable error) throws E {
                throw (E)error;
            }
        }
        java.lang.Object[] __ipndFrame0 = new java.lang.Object[9];
        java.lang.Object[] __ipndStack0 = new java.lang.Object[4];
        __ipndFrame0[0] = var0;
        __ipndFrame0[1] = var1;
        int __ipndState0 = 0;
        try {
        while (true) {
            switch (__ipndState0) {
                case 0: {
                    __ipndFrame0[2] = 0;
                    int __ipndValue0_2_0 = ((int)(((java.lang.Integer)(__ipndFrame0[1])).intValue()));
                    __ipndFrame0[3] = __ipndValue0_2_0 + 1;
                    __ipndFrame0[4] = ((int)(((java.lang.Integer)(__ipndFrame0[1])).intValue()));
                    int __ipndValue0_9_0 = ((int)(((java.lang.Integer)(__ipndFrame0[1])).intValue()));
                    byte[][] __ipndValue0_10_1 = c.v;
                    int __ipndValue0_13_2 = ((int)(((java.lang.Integer)(__ipndFrame0[0])).intValue()));
                    java.lang.Object __ipndValue0_14_1 = (((java.lang.Object[])(__ipndValue0_10_1)))[__ipndValue0_13_2];
                    int __ipndValue0_15_1 = java.lang.reflect.Array.getLength(__ipndValue0_14_1);
                    int __ipndValue0_17_1 = __ipndValue0_15_1 >> 1;
                    int __ipndValue0_19_1 = __ipndValue0_17_1 - 1;
                    __ipndState0 = (__ipndValue0_9_0 != __ipndValue0_19_1) ? 30 : 23;
                    continue;
                }
                case 23: {
                    __ipndFrame0[3] = ((int)(((java.lang.Integer)(__ipndFrame0[1])).intValue()));
                    int __ipndValue0_25_0 = ((int)(((java.lang.Integer)(__ipndFrame0[1])).intValue()));
                    __ipndFrame0[4] = __ipndValue0_25_0 - 1;
                    __ipndState0 = 30;
                    continue;
                }
                case 30: {
                    int __ipndValue0_30_0 = ((int)(((java.lang.Integer)(__ipndFrame0[4])).intValue()));
                    __ipndState0 = (__ipndValue0_30_0 != -1) ? 38 : 36;
                    continue;
                }
                case 36: {
                    return ((byte)(((int)(0))));
                }
                case 38: {
                    int __ipndValue0_38_0 = ((int)(((java.lang.Integer)(__ipndFrame0[4])).intValue()));
                    __ipndFrame0[5] = __ipndValue0_38_0 << 1;
                    int __ipndValue0_44_0 = ((int)(((java.lang.Integer)(__ipndFrame0[3])).intValue()));
                    __ipndFrame0[6] = __ipndValue0_44_0 << 1;
                    byte[][] __ipndValue0_49_0 = c.v;
                    int __ipndValue0_52_1 = ((int)(((java.lang.Integer)(__ipndFrame0[0])).intValue()));
                    java.lang.Object __ipndValue0_53_0 = (((java.lang.Object[])(__ipndValue0_49_0)))[__ipndValue0_52_1];
                    int __ipndValue0_54_1 = ((int)(((java.lang.Integer)(__ipndFrame0[6])).intValue()));
                    int __ipndValue0_56_0 = (__ipndValue0_53_0 instanceof boolean[] ? (((boolean[])(__ipndValue0_53_0))[__ipndValue0_54_1] ? 1 : 0) : ((byte[])(__ipndValue0_53_0))[__ipndValue0_54_1]);
                    byte[][] __ipndValue0_57_1 = c.v;
                    int __ipndValue0_60_2 = ((int)(((java.lang.Integer)(__ipndFrame0[0])).intValue()));
                    java.lang.Object __ipndValue0_61_1 = (((java.lang.Object[])(__ipndValue0_57_1)))[__ipndValue0_60_2];
                    int __ipndValue0_62_2 = ((int)(((java.lang.Integer)(__ipndFrame0[5])).intValue()));
                    int __ipndValue0_64_1 = (__ipndValue0_61_1 instanceof boolean[] ? (((boolean[])(__ipndValue0_61_1))[__ipndValue0_62_2] ? 1 : 0) : ((byte[])(__ipndValue0_61_1))[__ipndValue0_62_2]);
                    __ipndFrame0[7] = __ipndValue0_56_0 - __ipndValue0_64_1;
                    byte[][] __ipndValue0_68_0 = c.v;
                    int __ipndValue0_71_1 = ((int)(((java.lang.Integer)(__ipndFrame0[0])).intValue()));
                    java.lang.Object __ipndValue0_72_0 = (((java.lang.Object[])(__ipndValue0_68_0)))[__ipndValue0_71_1];
                    int __ipndValue0_73_1 = ((int)(((java.lang.Integer)(__ipndFrame0[6])).intValue()));
                    int __ipndValue0_76_1 = __ipndValue0_73_1 + 1;
                    int __ipndValue0_77_0 = (__ipndValue0_72_0 instanceof boolean[] ? (((boolean[])(__ipndValue0_72_0))[__ipndValue0_76_1] ? 1 : 0) : ((byte[])(__ipndValue0_72_0))[__ipndValue0_76_1]);
                    byte[][] __ipndValue0_78_1 = c.v;
                    int __ipndValue0_81_2 = ((int)(((java.lang.Integer)(__ipndFrame0[0])).intValue()));
                    java.lang.Object __ipndValue0_82_1 = (((java.lang.Object[])(__ipndValue0_78_1)))[__ipndValue0_81_2];
                    int __ipndValue0_83_2 = ((int)(((java.lang.Integer)(__ipndFrame0[5])).intValue()));
                    int __ipndValue0_86_2 = __ipndValue0_83_2 + 1;
                    int __ipndValue0_87_1 = (__ipndValue0_82_1 instanceof boolean[] ? (((boolean[])(__ipndValue0_82_1))[__ipndValue0_86_2] ? 1 : 0) : ((byte[])(__ipndValue0_82_1))[__ipndValue0_86_2]);
                    __ipndFrame0[8] = __ipndValue0_77_0 - __ipndValue0_87_1;
                    int __ipndValue0_91_0 = ((int)(((java.lang.Integer)(__ipndFrame0[7])).intValue()));
                    __ipndState0 = (__ipndValue0_91_0 != 0) ? 106 : 96;
                    continue;
                }
                case 96: {
                    int __ipndValue0_96_0 = ((int)(((java.lang.Integer)(__ipndFrame0[8])).intValue()));
                    __ipndState0 = (__ipndValue0_96_0 != -1) ? 106 : 102;
                    continue;
                }
                case 102: {
                    __ipndStack0[0] = 0;
                    __ipndState0 = 214;
                    continue;
                }
                case 106: {
                    int __ipndValue0_106_0 = ((int)(((java.lang.Integer)(__ipndFrame0[7])).intValue()));
                    __ipndState0 = (__ipndValue0_106_0 != 1) ? 122 : 112;
                    continue;
                }
                case 112: {
                    int __ipndValue0_112_0 = ((int)(((java.lang.Integer)(__ipndFrame0[8])).intValue()));
                    __ipndState0 = (__ipndValue0_112_0 != -1) ? 122 : 118;
                    continue;
                }
                case 118: {
                    __ipndStack0[0] = 1;
                    __ipndState0 = 214;
                    continue;
                }
                case 122: {
                    int __ipndValue0_122_0 = ((int)(((java.lang.Integer)(__ipndFrame0[7])).intValue()));
                    __ipndState0 = (__ipndValue0_122_0 != 1) ? 137 : 128;
                    continue;
                }
                case 128: {
                    int __ipndValue0_128_0 = ((int)(((java.lang.Integer)(__ipndFrame0[8])).intValue()));
                    __ipndState0 = (__ipndValue0_128_0 != 0) ? 137 : 133;
                    continue;
                }
                case 133: {
                    __ipndStack0[0] = 2;
                    __ipndState0 = 214;
                    continue;
                }
                case 137: {
                    int __ipndValue0_137_0 = ((int)(((java.lang.Integer)(__ipndFrame0[7])).intValue()));
                    __ipndState0 = (__ipndValue0_137_0 != 1) ? 153 : 143;
                    continue;
                }
                case 143: {
                    int __ipndValue0_143_0 = ((int)(((java.lang.Integer)(__ipndFrame0[8])).intValue()));
                    __ipndState0 = (__ipndValue0_143_0 != 1) ? 153 : 149;
                    continue;
                }
                case 149: {
                    __ipndStack0[0] = 3;
                    __ipndState0 = 214;
                    continue;
                }
                case 153: {
                    int __ipndValue0_153_0 = ((int)(((java.lang.Integer)(__ipndFrame0[7])).intValue()));
                    __ipndState0 = (__ipndValue0_153_0 != 0) ? 168 : 158;
                    continue;
                }
                case 158: {
                    int __ipndValue0_158_0 = ((int)(((java.lang.Integer)(__ipndFrame0[8])).intValue()));
                    __ipndState0 = (__ipndValue0_158_0 != 1) ? 168 : 164;
                    continue;
                }
                case 164: {
                    __ipndStack0[0] = 4;
                    __ipndState0 = 214;
                    continue;
                }
                case 168: {
                    int __ipndValue0_168_0 = ((int)(((java.lang.Integer)(__ipndFrame0[7])).intValue()));
                    __ipndState0 = (__ipndValue0_168_0 != -1) ? 184 : 174;
                    continue;
                }
                case 174: {
                    int __ipndValue0_174_0 = ((int)(((java.lang.Integer)(__ipndFrame0[8])).intValue()));
                    __ipndState0 = (__ipndValue0_174_0 != 1) ? 184 : 180;
                    continue;
                }
                case 180: {
                    __ipndStack0[0] = 5;
                    __ipndState0 = 214;
                    continue;
                }
                case 184: {
                    int __ipndValue0_184_0 = ((int)(((java.lang.Integer)(__ipndFrame0[7])).intValue()));
                    __ipndState0 = (__ipndValue0_184_0 != -1) ? 200 : 190;
                    continue;
                }
                case 190: {
                    int __ipndValue0_190_0 = ((int)(((java.lang.Integer)(__ipndFrame0[8])).intValue()));
                    __ipndState0 = (__ipndValue0_190_0 != 0) ? 200 : 195;
                    continue;
                }
                case 195: {
                    __ipndStack0[0] = 6;
                    __ipndState0 = 214;
                    continue;
                }
                case 200: {
                    int __ipndValue0_200_0 = ((int)(((java.lang.Integer)(__ipndFrame0[7])).intValue()));
                    __ipndState0 = (__ipndValue0_200_0 != -1) ? 215 : 206;
                    continue;
                }
                case 206: {
                    int __ipndValue0_206_0 = ((int)(((java.lang.Integer)(__ipndFrame0[8])).intValue()));
                    __ipndState0 = (__ipndValue0_206_0 != -1) ? 215 : 212;
                    continue;
                }
                case 212: {
                    __ipndStack0[0] = 7;
                    __ipndState0 = 214;
                    continue;
                }
                case 214: {
                    java.lang.Object __ipndIncoming0_0 = __ipndStack0[0];
                    __ipndStack0[0] = null;
                    __ipndFrame0[2] = ((int)(((java.lang.Integer)(__ipndIncoming0_0)).intValue()));
                    __ipndState0 = 215;
                    continue;
                }
                case 215: {
                    return ((byte)(((int)(((int)(((java.lang.Integer)(__ipndFrame0[2])).intValue()))))));
                }
                default: throw new java.lang.IllegalStateException();
            }
        }
        } catch (java.lang.Throwable __ipndError0) {
            throw new __ipndThrow0().<java.lang.RuntimeException>raise(__ipndError0);
        }
    }

    static boolean b(int var0) {
        if (w[var0] == -1) {
            return true;
        }
        return false;
    }

    public static boolean c(int var0) {
        int var1 = 0;
        if (v[var0] != null) {
            int var2 = w[var0];
            var1 = w[var0] == v[var0].length - 1 ? 1 : 0;
        }
        return var1 != 0;
    }

    private boolean c(int var1, int var2, int var3) {
        if ((var1 < 0) || ((var2 < 0) || ((var1 >= this.B.length) || (!(var2 < this.B[0].length))))) {
            return true;
        }
        int var4 = this.B[var1][var2];
        if (this.B[var1][var2] == 0) {
            return false;
        }
        if (!(var4 <= 0) && (!(var4 >= 16384))) {
            return true;
        }
        int var5 = var4 - 16384;
        switch (var3) {
            case 0:
                return true;
            case 4:
                return false;
            case 2:
                if (e.aV[var5][4] == e.aq) {
                    return false;
                }
                return true;
            case 3:
                if (e.aV[var5][4] != e.aq) {
                    return false;
                }
                return true;
            case 1:
            default:
                return false;
        }
    }

    public static void d(int var0) {
        v[var0] = null;
        w[var0] = 0;
        int var1 = var0 << 1;
        x[var1] = -1;
        x[var1 + 1] = -1;
    }

    public final int[] b(int var1, int var2) {
        class __ipndThrow0 {
            <E extends java.lang.Throwable> java.lang.RuntimeException raise(java.lang.Throwable error) throws E {
                throw (E)error;
            }
        }
        java.lang.Object[] __ipndFrame0 = new java.lang.Object[13];
        java.lang.Object[] __ipndStack0 = new java.lang.Object[4];
        __ipndFrame0[1] = var1;
        __ipndFrame0[2] = var2;
        int __ipndState0 = 0;
        try {
        while (true) {
            switch (__ipndState0) {
                case 0: {
                    __ipndFrame0[3] = ((java.lang.Object)(new int[2]));
                    int __ipndValue0_4_0 = ((int)(((java.lang.Integer)(__ipndFrame0[1])).intValue()));
                    __ipndFrame0[4] = __ipndValue0_4_0 << 1;
                    int[] __ipndValue0_9_0 = c.x;
                    int __ipndValue0_12_1 = ((int)(((java.lang.Integer)(__ipndFrame0[4])).intValue()));
                    __ipndFrame0[5] = (__ipndValue0_9_0)[__ipndValue0_12_1];
                    int[] __ipndValue0_17_0 = c.x;
                    int __ipndValue0_20_1 = ((int)(((java.lang.Integer)(__ipndFrame0[4])).intValue()));
                    int __ipndValue0_23_1 = __ipndValue0_20_1 + 1;
                    __ipndFrame0[6] = (__ipndValue0_17_0)[__ipndValue0_23_1];
                    byte[][] __ipndValue0_27_0 = c.v;
                    int __ipndValue0_30_1 = ((int)(((java.lang.Integer)(__ipndFrame0[1])).intValue()));
                    java.lang.Object __ipndValue0_31_0 = (((java.lang.Object[])(__ipndValue0_27_0)))[__ipndValue0_30_1];
                    __ipndState0 = (__ipndValue0_31_0 != null) ? 47 : 35;
                    continue;
                }
                case 35: {
                    java.lang.Object __ipndValue0_35_0 = __ipndFrame0[3];
                    int __ipndValue0_37_2 = ((int)(((java.lang.Integer)(__ipndFrame0[5])).intValue()));
                    (((int[])(__ipndValue0_35_0)))[0] = __ipndValue0_37_2;
                    java.lang.Object __ipndValue0_40_0 = __ipndFrame0[3];
                    int __ipndValue0_42_2 = ((int)(((java.lang.Integer)(__ipndFrame0[6])).intValue()));
                    (((int[])(__ipndValue0_40_0)))[1] = __ipndValue0_42_2;
                    return ((int[])(__ipndFrame0[3]));
                }
                case 47: {
                    int __ipndValue0_47_0 = ((int)(((java.lang.Integer)(__ipndFrame0[1])).intValue()));
                    int __ipndValue0_48_0 = ((int)(((c.b(__ipndValue0_47_0)) ? 1 : 0)));
                    __ipndState0 = (__ipndValue0_48_0 == 0) ? 66 : 54;
                    continue;
                }
                case 54: {
                    java.lang.Object __ipndValue0_54_0 = __ipndFrame0[3];
                    int __ipndValue0_56_2 = ((int)(((java.lang.Integer)(__ipndFrame0[5])).intValue()));
                    (((int[])(__ipndValue0_54_0)))[0] = __ipndValue0_56_2;
                    java.lang.Object __ipndValue0_59_0 = __ipndFrame0[3];
                    int __ipndValue0_61_2 = ((int)(((java.lang.Integer)(__ipndFrame0[6])).intValue()));
                    (((int[])(__ipndValue0_59_0)))[1] = __ipndValue0_61_2;
                    return ((int[])(__ipndFrame0[3]));
                }
                case 66: {
                    int[] __ipndValue0_66_0 = c.w;
                    int __ipndValue0_69_1 = ((int)(((java.lang.Integer)(__ipndFrame0[1])).intValue()));
                    int __ipndValue0_70_0 = (__ipndValue0_66_0)[__ipndValue0_69_1];
                    __ipndFrame0[7] = __ipndValue0_70_0;
                    byte[][] __ipndValue0_74_1 = c.v;
                    int __ipndValue0_77_2 = ((int)(((java.lang.Integer)(__ipndFrame0[1])).intValue()));
                    java.lang.Object __ipndValue0_78_1 = (((java.lang.Object[])(__ipndValue0_74_1)))[__ipndValue0_77_2];
                    int __ipndValue0_79_1 = java.lang.reflect.Array.getLength(__ipndValue0_78_1);
                    int __ipndValue0_81_1 = __ipndValue0_79_1 >> 1;
                    int __ipndValue0_83_1 = __ipndValue0_81_1 - 1;
                    __ipndState0 = (__ipndValue0_70_0 != __ipndValue0_83_1) ? 105 : 87;
                    continue;
                }
                case 87: {
                    java.lang.Object __ipndValue0_87_0 = __ipndFrame0[3];
                    int __ipndValue0_89_2 = ((int)(((java.lang.Integer)(__ipndFrame0[5])).intValue()));
                    (((int[])(__ipndValue0_87_0)))[0] = __ipndValue0_89_2;
                    java.lang.Object __ipndValue0_92_0 = __ipndFrame0[3];
                    int __ipndValue0_94_2 = ((int)(((java.lang.Integer)(__ipndFrame0[6])).intValue()));
                    (((int[])(__ipndValue0_92_0)))[1] = __ipndValue0_94_2;
                    int[] __ipndValue0_97_0 = c.w;
                    int __ipndValue0_100_1 = ((int)(((java.lang.Integer)(__ipndFrame0[1])).intValue()));
                    (__ipndValue0_97_0)[__ipndValue0_100_1] = -1;
                    return ((int[])(__ipndFrame0[3]));
                }
                case 105: {
                    int __ipndValue0_105_0 = ((int)(((java.lang.Integer)(__ipndFrame0[7])).intValue()));
                    int __ipndValue0_108_0 = __ipndValue0_105_0 + 1;
                    __ipndFrame0[8] = __ipndValue0_108_0 << 1;
                    byte[][] __ipndValue0_113_0 = c.v;
                    int __ipndValue0_116_1 = ((int)(((java.lang.Integer)(__ipndFrame0[1])).intValue()));
                    java.lang.Object __ipndValue0_117_0 = (((java.lang.Object[])(__ipndValue0_113_0)))[__ipndValue0_116_1];
                    int __ipndValue0_118_1 = ((int)(((java.lang.Integer)(__ipndFrame0[8])).intValue()));
                    __ipndFrame0[9] = (__ipndValue0_117_0 instanceof boolean[] ? (((boolean[])(__ipndValue0_117_0))[__ipndValue0_118_1] ? 1 : 0) : ((byte[])(__ipndValue0_117_0))[__ipndValue0_118_1]);
                    byte[][] __ipndValue0_123_0 = c.v;
                    int __ipndValue0_126_1 = ((int)(((java.lang.Integer)(__ipndFrame0[1])).intValue()));
                    java.lang.Object __ipndValue0_127_0 = (((java.lang.Object[])(__ipndValue0_123_0)))[__ipndValue0_126_1];
                    int __ipndValue0_128_1 = ((int)(((java.lang.Integer)(__ipndFrame0[8])).intValue()));
                    int __ipndValue0_131_1 = __ipndValue0_128_1 + 1;
                    __ipndFrame0[10] = (__ipndValue0_127_0 instanceof boolean[] ? (((boolean[])(__ipndValue0_127_0))[__ipndValue0_131_1] ? 1 : 0) : ((byte[])(__ipndValue0_127_0))[__ipndValue0_131_1]);
                    __ipndFrame0[11] = 0;
                    int __ipndValue0_138_0 = ((int)(((java.lang.Integer)(__ipndFrame0[1])).intValue()));
                    int __ipndValue0_139_1 = ((int)(((java.lang.Integer)(__ipndFrame0[7])).intValue()));
                    int __ipndValue0_141_0 = ((int)(((int)(c.c(__ipndValue0_138_0, __ipndValue0_139_1)))));
                    __ipndFrame0[12] = __ipndValue0_141_0;
                    __ipndState0 = (__ipndValue0_141_0 != 1) ? 182 : 151;
                    continue;
                }
                case 151: {
                    int __ipndValue0_152_1 = ((int)(((java.lang.Integer)(__ipndFrame0[5])).intValue()));
                    int __ipndValue0_155_1 = __ipndValue0_152_1 + 1;
                    int __ipndValue0_156_2 = ((int)(((java.lang.Integer)(__ipndFrame0[6])).intValue()));
                    int __ipndValue0_158_3 = ((int)(((java.lang.Integer)(__ipndFrame0[2])).intValue()));
                    int __ipndValue0_159_0 = ((int)(((this.c(__ipndValue0_155_1, __ipndValue0_156_2, __ipndValue0_158_3)) ? 1 : 0)));
                    __ipndState0 = (__ipndValue0_159_0 == 0) ? 182 : 165;
                    continue;
                }
                case 165: {
                    int __ipndValue0_166_1 = ((int)(((java.lang.Integer)(__ipndFrame0[5])).intValue()));
                    int __ipndValue0_168_2 = ((int)(((java.lang.Integer)(__ipndFrame0[6])).intValue()));
                    int __ipndValue0_171_2 = __ipndValue0_168_2 - 1;
                    int __ipndValue0_172_3 = ((int)(((java.lang.Integer)(__ipndFrame0[2])).intValue()));
                    int __ipndValue0_173_0 = ((int)(((this.c(__ipndValue0_166_1, __ipndValue0_171_2, __ipndValue0_172_3)) ? 1 : 0)));
                    __ipndState0 = (__ipndValue0_173_0 == 0) ? 182 : 179;
                    continue;
                }
                case 179: {
                    __ipndState0 = 291;
                    continue;
                }
                case 182: {
                    int __ipndValue0_182_0 = ((int)(((java.lang.Integer)(__ipndFrame0[12])).intValue()));
                    __ipndState0 = (__ipndValue0_182_0 != 3) ? 219 : 188;
                    continue;
                }
                case 188: {
                    int __ipndValue0_189_1 = ((int)(((java.lang.Integer)(__ipndFrame0[5])).intValue()));
                    int __ipndValue0_192_1 = __ipndValue0_189_1 + 1;
                    int __ipndValue0_193_2 = ((int)(((java.lang.Integer)(__ipndFrame0[6])).intValue()));
                    int __ipndValue0_195_3 = ((int)(((java.lang.Integer)(__ipndFrame0[2])).intValue()));
                    int __ipndValue0_196_0 = ((int)(((this.c(__ipndValue0_192_1, __ipndValue0_193_2, __ipndValue0_195_3)) ? 1 : 0)));
                    __ipndState0 = (__ipndValue0_196_0 == 0) ? 219 : 202;
                    continue;
                }
                case 202: {
                    int __ipndValue0_203_1 = ((int)(((java.lang.Integer)(__ipndFrame0[5])).intValue()));
                    int __ipndValue0_205_2 = ((int)(((java.lang.Integer)(__ipndFrame0[6])).intValue()));
                    int __ipndValue0_208_2 = __ipndValue0_205_2 + 1;
                    int __ipndValue0_209_3 = ((int)(((java.lang.Integer)(__ipndFrame0[2])).intValue()));
                    int __ipndValue0_210_0 = ((int)(((this.c(__ipndValue0_203_1, __ipndValue0_208_2, __ipndValue0_209_3)) ? 1 : 0)));
                    __ipndState0 = (__ipndValue0_210_0 == 0) ? 219 : 216;
                    continue;
                }
                case 216: {
                    __ipndState0 = 291;
                    continue;
                }
                case 219: {
                    int __ipndValue0_219_0 = ((int)(((java.lang.Integer)(__ipndFrame0[12])).intValue()));
                    __ipndState0 = (__ipndValue0_219_0 != 5) ? 256 : 225;
                    continue;
                }
                case 225: {
                    int __ipndValue0_226_1 = ((int)(((java.lang.Integer)(__ipndFrame0[5])).intValue()));
                    int __ipndValue0_229_1 = __ipndValue0_226_1 - 1;
                    int __ipndValue0_230_2 = ((int)(((java.lang.Integer)(__ipndFrame0[6])).intValue()));
                    int __ipndValue0_232_3 = ((int)(((java.lang.Integer)(__ipndFrame0[2])).intValue()));
                    int __ipndValue0_233_0 = ((int)(((this.c(__ipndValue0_229_1, __ipndValue0_230_2, __ipndValue0_232_3)) ? 1 : 0)));
                    __ipndState0 = (__ipndValue0_233_0 == 0) ? 256 : 239;
                    continue;
                }
                case 239: {
                    int __ipndValue0_240_1 = ((int)(((java.lang.Integer)(__ipndFrame0[5])).intValue()));
                    int __ipndValue0_242_2 = ((int)(((java.lang.Integer)(__ipndFrame0[6])).intValue()));
                    int __ipndValue0_245_2 = __ipndValue0_242_2 + 1;
                    int __ipndValue0_246_3 = ((int)(((java.lang.Integer)(__ipndFrame0[2])).intValue()));
                    int __ipndValue0_247_0 = ((int)(((this.c(__ipndValue0_240_1, __ipndValue0_245_2, __ipndValue0_246_3)) ? 1 : 0)));
                    __ipndState0 = (__ipndValue0_247_0 == 0) ? 256 : 253;
                    continue;
                }
                case 253: {
                    __ipndState0 = 291;
                    continue;
                }
                case 256: {
                    int __ipndValue0_256_0 = ((int)(((java.lang.Integer)(__ipndFrame0[12])).intValue()));
                    __ipndState0 = (__ipndValue0_256_0 != 7) ? 294 : 263;
                    continue;
                }
                case 263: {
                    int __ipndValue0_264_1 = ((int)(((java.lang.Integer)(__ipndFrame0[5])).intValue()));
                    int __ipndValue0_267_1 = __ipndValue0_264_1 - 1;
                    int __ipndValue0_268_2 = ((int)(((java.lang.Integer)(__ipndFrame0[6])).intValue()));
                    int __ipndValue0_270_3 = ((int)(((java.lang.Integer)(__ipndFrame0[2])).intValue()));
                    int __ipndValue0_271_0 = ((int)(((this.c(__ipndValue0_267_1, __ipndValue0_268_2, __ipndValue0_270_3)) ? 1 : 0)));
                    __ipndState0 = (__ipndValue0_271_0 == 0) ? 294 : 277;
                    continue;
                }
                case 277: {
                    int __ipndValue0_278_1 = ((int)(((java.lang.Integer)(__ipndFrame0[5])).intValue()));
                    int __ipndValue0_280_2 = ((int)(((java.lang.Integer)(__ipndFrame0[6])).intValue()));
                    int __ipndValue0_283_2 = __ipndValue0_280_2 - 1;
                    int __ipndValue0_284_3 = ((int)(((java.lang.Integer)(__ipndFrame0[2])).intValue()));
                    int __ipndValue0_285_0 = ((int)(((this.c(__ipndValue0_278_1, __ipndValue0_283_2, __ipndValue0_284_3)) ? 1 : 0)));
                    __ipndState0 = (__ipndValue0_285_0 == 0) ? 294 : 291;
                    continue;
                }
                case 291: {
                    __ipndFrame0[11] = 1;
                    __ipndState0 = 294;
                    continue;
                }
                case 294: {
                    int __ipndValue0_295_1 = ((int)(((java.lang.Integer)(__ipndFrame0[9])).intValue()));
                    int __ipndValue0_297_2 = ((int)(((java.lang.Integer)(__ipndFrame0[10])).intValue()));
                    int __ipndValue0_299_3 = ((int)(((java.lang.Integer)(__ipndFrame0[2])).intValue()));
                    int __ipndValue0_300_0 = ((int)(((this.c(__ipndValue0_295_1, __ipndValue0_297_2, __ipndValue0_299_3)) ? 1 : 0)));
                    __ipndState0 = (__ipndValue0_300_0 != 0) ? 311 : 306;
                    continue;
                }
                case 306: {
                    int __ipndValue0_306_0 = ((int)(((java.lang.Integer)(__ipndFrame0[11])).intValue()));
                    __ipndState0 = (__ipndValue0_306_0 == 0) ? 323 : 311;
                    continue;
                }
                case 311: {
                    java.lang.Object __ipndValue0_311_0 = __ipndFrame0[3];
                    int __ipndValue0_313_2 = ((int)(((java.lang.Integer)(__ipndFrame0[5])).intValue()));
                    (((int[])(__ipndValue0_311_0)))[0] = __ipndValue0_313_2;
                    java.lang.Object __ipndValue0_316_0 = __ipndFrame0[3];
                    int __ipndValue0_318_2 = ((int)(((java.lang.Integer)(__ipndFrame0[6])).intValue()));
                    (((int[])(__ipndValue0_316_0)))[1] = __ipndValue0_318_2;
                    return ((int[])(__ipndFrame0[3]));
                }
                case 323: {
                    java.lang.Object __ipndValue0_323_0 = __ipndFrame0[3];
                    int __ipndValue0_325_2 = ((int)(((java.lang.Integer)(__ipndFrame0[9])).intValue()));
                    (((int[])(__ipndValue0_323_0)))[0] = __ipndValue0_325_2;
                    java.lang.Object __ipndValue0_328_0 = __ipndFrame0[3];
                    int __ipndValue0_330_2 = ((int)(((java.lang.Integer)(__ipndFrame0[10])).intValue()));
                    (((int[])(__ipndValue0_328_0)))[1] = __ipndValue0_330_2;
                    int __ipndValue0_333_0 = ((int)(((java.lang.Integer)(__ipndFrame0[1])).intValue()));
                    __ipndFrame0[4] = __ipndValue0_333_0 << 1;
                    int[] __ipndValue0_338_0 = c.x;
                    int __ipndValue0_341_1 = ((int)(((java.lang.Integer)(__ipndFrame0[4])).intValue()));
                    int __ipndValue0_343_2 = ((int)(((java.lang.Integer)(__ipndFrame0[9])).intValue()));
                    (__ipndValue0_338_0)[__ipndValue0_341_1] = __ipndValue0_343_2;
                    int[] __ipndValue0_346_0 = c.x;
                    int __ipndValue0_349_1 = ((int)(((java.lang.Integer)(__ipndFrame0[4])).intValue()));
                    int __ipndValue0_352_1 = __ipndValue0_349_1 + 1;
                    int __ipndValue0_353_2 = ((int)(((java.lang.Integer)(__ipndFrame0[10])).intValue()));
                    (__ipndValue0_346_0)[__ipndValue0_352_1] = __ipndValue0_353_2;
                    int[] __ipndValue0_356_0 = c.w;
                    int __ipndValue0_359_1 = ((int)(((java.lang.Integer)(__ipndFrame0[1])).intValue()));
                    int tmp0 = __ipndValue0_359_1;
                    int[] tmp1 = __ipndValue0_356_0;
                    int[] __ipndValue0_360_0 = tmp1;
                    int __ipndValue0_360_1 = tmp0;
                    int[] __ipndValue0_360_2 = tmp1;
                    int __ipndValue0_360_3 = tmp0;
                    int __ipndValue0_361_2 = (__ipndValue0_360_2)[__ipndValue0_360_3];
                    int __ipndValue0_363_2 = __ipndValue0_361_2 + 1;
                    (__ipndValue0_360_0)[__ipndValue0_360_1] = __ipndValue0_363_2;
                    return ((int[])(__ipndFrame0[3]));
                }
                default: throw new java.lang.IllegalStateException();
            }
        }
        } catch (java.lang.Throwable __ipndError0) {
            throw new __ipndThrow0().<java.lang.RuntimeException>raise(__ipndError0);
        }
    }

    public static boolean a(int var0, int var1, int var2) {
        if (var0 < 0) {
            return false;
        }
        v[var0] = null;
        w[var0] = 0;
        int var3 = var0 << 1;
        x[var3] = var1;
        x[var3 + 1] = var2;
        return true;
    }

    public final int a(int var1, int var2, int var3, int var4) {
        if (var1 < 0) {
            return 0;
        }
        int var5 = var1 << 1;
        int var6 = x[var5];
        int var7 = x[var5 + 1];
        if (!(var6 != var2) && (!(var7 != var3))) {
            return 0;
        }
        if ((var6 < 0) || (!(var7 >= 0))) {
            return 0;
        }
        int var8 = this.a(var6, var7, var2, var3, var4);
        b = System.currentTimeMillis() - a;
        if (var8 >= 0) {
            if (var8 > 0) {
                int var9 = j.length;
                v[var1] = new byte[var9];
                System.arraycopy(j, 0, v[var1], 0, var9);
                w[var1] = 0;
                return var9 >> 1;
            }
            v[var1] = null;
            w[var1] = 0;
            return 0;
        }
        if (var8 == -2) {
            v[var1] = null;
            w[var1] = 0;
            return -2;
        }
        return var8;
    }
}
