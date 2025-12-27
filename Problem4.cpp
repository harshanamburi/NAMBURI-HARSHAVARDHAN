#include <iostream>
#include <vector>
using namespace std;

int main() {
    int n;
    cin >> n;  

    vector<int> arr(n);
    for (int i = 0; i < n; i++) {
        cin >> arr[i];  
    }

    for (int i = 1; i <= 9; i++) {
        int count = 0;
        for (int num : arr) {
            if (num % i == 0) count++;
        }
        cout << i << ": " << count;
        if (i < 9) cout << ", ";
    }

    return 0;
}
