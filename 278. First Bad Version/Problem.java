
public class Problem extends VersionControl {
    public int firstBadVersion(int n) {
        
        int low = 1, high = n;
        long version = 0;

        while(low <= high){
            int mid = low + (high  -low)  /2;

            if(isBadVersion(mid) == false){
                low = mid + 1;
            }else{
                high = mid - 1;
                version = mid;
            }
        }

        return (int)version;
    }
}