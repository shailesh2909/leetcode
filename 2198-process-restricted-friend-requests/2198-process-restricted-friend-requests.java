class DisjointSet
{
    List<Integer> size = new ArrayList<>();
    List<Integer> parent = new ArrayList<>();

    public DisjointSet(int n)
    {
        for(int i = 0; i < n; i++)
        {
            parent.add(i);
            size.add(1);
        }
    }

    public int findUpar(int node)
    {
        if(node == parent.get(node)) return node;

        int ulp = findUpar(parent.get(node));
        parent.set(node, ulp);
        return ulp;
    }

    public void unionBySize(int u, int v)
    {
        int ulp_u = findUpar(u);
        int ulp_v = findUpar(v);

        if(ulp_u == ulp_v) return;

        if(size.get(ulp_u) < size.get(ulp_v))
        {
            parent.set(ulp_u, ulp_v);
            size.set(ulp_v, size.get(ulp_v) + size.get(ulp_u));
        }
        else
        {
            parent.set(ulp_v, ulp_u);
            size.set(ulp_u, size.get(ulp_v) + size.get(ulp_u));
        }
    }
}

class Solution {
    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {

        DisjointSet ds = new DisjointSet(n);
        boolean[] res = new boolean[requests.length];

        for(int i = 0; i < requests.length; i++)
        {
            int u = requests[i][0];
            int v = requests[i][1];

            int ulp_u = ds.findUpar(u);
            int ulp_v = ds.findUpar(v);

            if(ulp_u == ulp_v)
            {
                res[i] = true;
                continue;
            }

            boolean flag = true;

            for(int[] r : restrictions)
            {
                int px = ds.findUpar(r[0]);
                int py = ds.findUpar(r[1]);

                if((px == ulp_u && py == ulp_v) || (px == ulp_v && py == ulp_u))
                {
                    flag = false;
                    break;
                }
            }

            if(flag)
            {
                ds.unionBySize(u, v);
                res[i] = true;
            }
            else
            {
                res[i] = false;
            }
        }

        return res;
    }
}